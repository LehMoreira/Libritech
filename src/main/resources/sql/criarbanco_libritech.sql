create database db_libritech;
use db_libritech;
create table usuario(
	id integer auto_increment primary key,
	nome varchar(150),
    cpf char(11) unique key,
    email varchar(150) unique key,
    senha varchar(250) not null,
    tipo varchar(25) not null
);

create table endereco(
	id integer auto_increment primary key,
    logradouro varchar (250) not null,
    bairro varchar (250) not null,
    cidade varchar (250) not null,
    uf char(2) not null,
    id_usuario integer not null,
    foreign key (id_usuario) references usuario(id) on delete cascade
);
    
create table livro(
	id integer auto_increment primary key,
    titulo varchar (250),
    autor varchar (200),
    isbn varchar(25) unique key,
    preco_custo decimal(10,2),
    estoque integer,
    status varchar(25)
    
);
create table emprestimo(
	id integer auto_increment primary key,
    id_usuario integer not null,
    id_livro integer not null,
    data_saida datetime default CURRENT_TIMESTAMP,
    data_prevista date not null,
    data_devolucao datetime default null,
    foreign key (id_usuario) references usuario(id),
    foreign key (id_livro) references livro(id)
);
create table reserva(
    id integer AUTO_INCREMENT PRIMARY KEY,
    id_usuario integer NOT NULL,
    id_livro integer NOT NULL,
    data_reserva datetime default CURRENT_TIMESTAMP,
    data_retirada_prevista date,
    status varchar (50),
    FOREIGN KEY(id_usuario) REFERENCES usuario(id),
    FOREIGN KEY(id_livro) REFERENCES livro(id)
);
create table multas(
	id integer auto_increment primary key,
    id_emprestimo integer not null,
    valor decimal(10,2) not null,
    pago TINYINT not null,
    foreign key (id_emprestimo) references emprestimo(id)
);

create table log_auditoria(
	id integer auto_increment primary key,
    tabela_afetada varchar(20),
    acao varchar(50),
    usuario_responsavel varchar(150),
    dados_antigos text,
    data_hora timestamp default CURRENT_TIMESTAMP
);

create view vw_acervo_publico as
select id, titulo, autor, isbn, estoque, status from livro;

create view vw_livros_atrasados as
select e.id as id_emprestimo, l.titulo, u.nome, u.email, e.data_saida, e.data_prevista, DATEDIFF(CURDATE(), e.data_prevista) AS dias_atraso
from emprestimo e join usuario u ON e.id_usuario = u.id
join livro l on e.id_livro = l.id
where e.data_devolucao is null and e.data_prevista < CURDATE();

create view vw_ranking_leitura as
select l.id, l.titulo, l.autor, COUNT(e.id) as total_emprestimos
from livro l join emprestimo e on l.id = e.id_livro
group by l.id, l.titulo, l.autor
order by total_emprestimos desc limit 10;

create view vw_dashboard_financeiro as
select COUNT(*) as quantidade_multas_pagas, SUM(valor) as total_arrecadado
from multas where pago = 1;

DELIMITER $$
CREATE PROCEDURE sp_transacao_emprestimo(
    IN p_id_usuario INT,
    IN p_id_livro INT,
	IN p_data_prevista DATE

)
BEGIN
    DECLARE v_estoque INT;
    DECLARE v_pendencias INT;

    START TRANSACTION;

    SELECT COUNT(*) INTO v_pendencias FROM multas m
    JOIN emprestimo e ON m.id_emprestimo = e.id
    WHERE e.id_usuario = p_id_usuario AND m.pago = 0;

    IF v_pendencias > 0 THEN
        ROLLBACK;
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Usuário possui multas pendentes';
    END IF;

    SELECT estoque INTO v_estoque FROM livro WHERE id = p_id_livro;

    IF v_estoque <= 0 THEN
        ROLLBACK;
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Livro sem estoque';
    END IF;

    INSERT INTO emprestimo(id_usuario, id_livro, data_prevista)
    VALUES(p_id_usuario, p_id_livro, p_data_prevista);

    UPDATE livro SET estoque = estoque - 1 WHERE id = p_id_livro;
    
    COMMIT;

END$$
DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_renovar_emprestimo(
    IN p_id_emprestimo INT
)
BEGIN

    DECLARE v_id_livro INT;
    DECLARE v_id_usuario INT;
    DECLARE v_data_prevista DATE;
    DECLARE v_nova_data DATE;
    DECLARE v_conflito INT;

    START TRANSACTION;

    SELECT id_livro, id_usuario, data_prevista INTO v_id_livro, v_id_usuario, v_data_prevista
    FROM emprestimo WHERE id = p_id_emprestimo AND data_devolucao IS NULL;

    IF v_id_livro IS NULL THEN
        ROLLBACK;
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Empréstimo não encontrado ou já devolvido';
    END IF;

    SET v_nova_data = DATE_ADD(v_data_prevista, INTERVAL 7 DAY);

    SELECT COUNT(*) INTO v_conflito
	FROM reserva
	WHERE id_livro = v_id_livro
	AND id_usuario <> v_id_usuario
	AND status = 'RESERVADO'
    AND data_retirada_prevista <= v_nova_data;

    IF v_conflito > 0 THEN

        ROLLBACK;

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Renovação negada. Existe reserva para este livro.';

    ELSE

        UPDATE emprestimo SET data_prevista = v_nova_data WHERE id = p_id_emprestimo;

        COMMIT;

    END IF;

END$$

DELIMITER ;
DELIMITER $$

CREATE PROCEDURE sp_calcular_multa(
    IN p_id_emprestimo INT,
    OUT valor_multa DECIMAL(10,2)
)
BEGIN

    DECLARE v_data_prevista DATE;
    DECLARE v_data_retorno DATE;
    DECLARE v_dias INT;

    SELECT data_prevista, COALESCE(data_devolucao, CURDATE())
    INTO v_data_prevista, v_data_retorno
    FROM emprestimo WHERE id = p_id_emprestimo;

    SET v_dias =
        DATEDIFF(v_data_retorno, v_data_prevista);

    IF v_dias > 0 THEN
        SET valor_multa = v_dias * 2.00;
    ELSE
        SET valor_multa = 0;
    END IF;

END$$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_transacao_cadastro_completo(
    IN p_nome VARCHAR(150),
    IN p_cpf CHAR(11),
    IN p_email VARCHAR(150),
    IN p_senha VARCHAR(250),
    IN p_tipo VARCHAR(25),
    IN p_logradouro VARCHAR(250),
    IN p_bairro VARCHAR(250),
    IN p_cidade VARCHAR(250),
    IN p_uf CHAR(2)
)
BEGIN

    DECLARE v_id_usuario INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Erro ao cadastrar usuário e endereço';
    END;

    START TRANSACTION;

    INSERT INTO usuario(nome, cpf, email, senha, tipo)
    VALUES(p_nome, p_cpf, p_email, p_senha, p_tipo);

    SET v_id_usuario = LAST_INSERT_ID();

    INSERT INTO endereco(logradouro, bairro, cidade, uf, id_usuario)
    VALUES(p_logradouro, p_bairro, p_cidade, p_uf, v_id_usuario);

    COMMIT;

END$$

DELIMITER ;
DELIMITER $$

CREATE TRIGGER trg_trava_horario_comercial
BEFORE INSERT ON emprestimo
FOR EACH ROW
BEGIN

    IF HOUR(NOW()) < 8
       OR HOUR(NOW()) >= 18 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Operação permitida apenas entre 08h e 18h';

    END IF;

END$$

DELIMITER ;
DELIMITER $$

CREATE TRIGGER trg_auditoria_delecao
AFTER DELETE ON livro
FOR EACH ROW
BEGIN

    INSERT INTO log_auditoria(tabela_afetada,acao,usuario_responsavel,dados_antigos)
    VALUES('livro','DELETE',USER(),
    CONCAT('ID=', OLD.id,', TITULO=', OLD.titulo,', ISBN=', OLD.isbn));

END$$

DELIMITER ;

DELIMITER $$

CREATE TRIGGER trg_limite_emprestimos
BEFORE INSERT ON emprestimo
FOR EACH ROW
BEGIN

    DECLARE v_total INT;

    SELECT COUNT(*) INTO v_total FROM emprestimo WHERE id_usuario = NEW.id_usuario AND data_devolucao IS NULL;

    IF v_total >= 3 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Limite de 3 empréstimos atingido';

    END IF;

END$$

DELIMITER ;

DELIMITER $$

CREATE TRIGGER trg_preventiva_estoque
BEFORE UPDATE ON livro
FOR EACH ROW
BEGIN

    IF NEW.estoque < 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Estoque não pode ficar negativo';

    END IF;

END$$

DELIMITER ;

CREATE INDEX idx_livro_titulo ON livro(titulo);

CREATE USER 'usr_gerente'@'localhost' IDENTIFIED BY 'senha123';

CREATE USER 'usr_bibliotecario'@'localhost' IDENTIFIED BY 'senha123';

CREATE USER 'usr_estagiario'@'localhost' IDENTIFIED BY 'senha123';

CREATE USER 'usr_aluno'@'localhost' IDENTIFIED BY 'senha123';

GRANT ALL PRIVILEGES ON db_libritech.* TO 'usr_gerente'@'localhost';

GRANT SELECT ON db_libritech.livro TO 'usr_bibliotecario'@'localhost';

GRANT SELECT ON db_libritech.usuario TO 'usr_bibliotecario'@'localhost';

GRANT SELECT, INSERT, UPDATE ON db_libritech.emprestimo TO 'usr_bibliotecario'@'localhost';

GRANT SELECT ON db_libritech.multas TO 'usr_bibliotecario'@'localhost';

GRANT SELECT ON db_libritech.livro TO 'usr_estagiario'@'localhost';

GRANT INSERT ON db_libritech.emprestimo TO 'usr_estagiario'@'localhost';

REVOKE DELETE ON db_libritech.livro FROM 'usr_estagiario'@'localhost';

GRANT SELECT ON db_libritech.vw_acervo_publico TO 'usr_aluno'@'localhost';

GRANT SELECT ON db_libritech.vw_livros_atrasados TO 'usr_aluno'@'localhost';

GRANT SELECT ON db_libritech.vw_ranking_leitura TO 'usr_aluno'@'localhost';
