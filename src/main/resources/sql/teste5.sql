INSERT INTO emprestimo(id_usuario,id_livro,data_prevista)
VALUES(1,1,'2026-07-10');

INSERT INTO emprestimo(id_usuario,id_livro,data_prevista)
VALUES(1,2,'2026-07-10');

INSERT INTO emprestimo(id_usuario,id_livro,data_prevista)
VALUES(1,3,'2026-07-10');

select * from emprestimo where id_usuario=1 and data_devolucao is null;
