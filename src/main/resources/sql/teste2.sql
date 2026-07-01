CALL sp_transacao_cadastro_completo(
    'Teste Rollback',
    '99999999999',
    'rollback@email.com',
    '123',
    'ALUNO',
    NULL,
    'Centro',
    'Campina Grande',
    'PB'
);

select * from log_auditoria;
