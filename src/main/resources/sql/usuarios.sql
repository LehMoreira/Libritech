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


SHOW GRANTS FOR 'usr_gerente'@'localhost';

SHOW GRANTS FOR 'usr_bibliotecario'@'localhost';

SHOW GRANTS FOR 'usr_estagiario'@'localhost';

SHOW GRANTS FOR 'usr_aluno'@'localhost';