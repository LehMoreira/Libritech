INSERT INTO usuario(nome, cpf, email, senha, tipo)
VALUES
('João Silva', '11111111111', 'joao@email.com', '123456', 'ALUNO'),
('Maria Souza', '22222222222', 'maria@email.com', '123456', 'ALUNO'),
('Carlos Lima', '33333333333', 'carlos@email.com', '123456', 'BIBLIOTECARIO'),
('Ana Costa', '44444444444', 'ana@email.com', '123456', 'GERENTE'),
('Pedro Alves', '55555555555', 'pedro@email.com', '123456', 'ESTAGIARIO');

INSERT INTO endereco(logradouro,bairro,cidade,uf,id_usuario)
VALUES
('Rua das Flores', 'Centro', 'Campina Grande', 'PB', 1),
('Rua A', 'Catolé', 'Campina Grande', 'PB', 2),
('Rua B', 'Liberdade', 'Campina Grande', 'PB', 3),
('Rua C', 'Prata', 'Campina Grande', 'PB', 4),
('Rua D', 'Cruzeiro', 'Campina Grande', 'PB', 5);

INSERT INTO livro(titulo,autor,isbn,preco_custo,estoque,status)
VALUES
('Clean Code', 'Robert Martin', '9780132350884', 80.00, 5, 'DISPONIVEL'),
('Java Efetivo', 'Joshua Bloch', '9788575225494', 95.00, 3, 'DISPONIVEL'),
('Spring Boot na Prática', 'Thiago Souza', '9788575221111', 70.00, 2, 'DISPONIVEL'),
('Arquitetura Limpa', 'Robert Martin', '9788550804606', 90.00, 0, 'INDISPONIVEL'),
('Padrões de Projeto', 'GoF', '9788573076104', 120.00, 1, 'DISPONIVEL');

INSERT INTO emprestimo(id_usuario,id_livro,data_saida,data_prevista,data_devolucao)
VALUES
(1,1,'2026-06-01 10:00:00','2026-06-10',NULL),(1,3,'2026-05-01 08:00:00','2026-05-10','2026-05-09 16:00:00'),(2,1,'2026-04-01 08:00:00','2026-04-10','2026-04-08 15:00:00'),
(1,1,'2026-03-01 08:00:00','2026-03-10','2026-03-09 15:00:00'),
(2,1,'2026-02-01 08:00:00','2026-02-10','2026-02-08 15:00:00'),
(1,2,'2026-01-01 08:00:00','2026-01-10','2026-01-09 15:00:00');

INSERT INTO multas(id_emprestimo,valor,pago)
VALUES
(1, 20.00, 0),(2, 10.00, 1),(3, 15.00, 1);

INSERT INTO reserva(id_usuario,id_livro,data_reserva,data_retirada_prevista,status)
VALUES
(2,1,'2026-07-30 09:00:00','2026-06-18','RESERVADO');

select * from log_auditoria;

