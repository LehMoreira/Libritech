CALL sp_renovar_emprestimo(1);

select * from emprestimo where id=1;

INSERT INTO emprestimo(id_usuario,id_livro,data_saida,data_prevista,data_devolucao)VALUES(1,1,'2026-06-01','2026-06-10','2026-06-15');

CALL sp_calcular_multa(1,@valor);

SELECT @valor;

select * from log_auditoria;

SELECT *
FROM reserva
WHERE id_livro = 1;