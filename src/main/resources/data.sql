-- Amanda Lash - dados de teste (ficticios)
-- Roda automaticamente junto com o schema.sql. Cada linha so insere se
-- ainda nao existir (checagem linha a linha, nao por tabela vazia), entao
-- e seguro reiniciar a aplicacao varias vezes: os dados nao duplicam.
--
-- Inclui 9 procedimentos, 15 clientes e 50 agendamentos (a maioria concluidos
-- nas ultimas semanas, alguns cancelados/faltas, e um punhado agendado para
-- hoje e os proximos dias) so para voce ja ver a Agenda, os Atendimentos e o
-- Dashboard com numeros de verdade.
--
-- Quando quiser tirar esses dados de teste: apague este arquivo e apague
-- o arquivo amanda-lash.db (ele e recriado do zero, vazio, no proximo start).

-- ================================================
-- PROCEDIMENTOS (guarda por nome, nao por tabela vazia)
-- ================================================
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Extensao de cilios (fio a fio)', 180.00, 120 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Extensao de cilios (fio a fio)');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Extensao de cilios (volume russo)', 220.00, 150 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Extensao de cilios (volume russo)');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Manutencao de cilios', 90.00, 60 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Manutencao de cilios');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Design de sobrancelha', 40.00, 30 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Design de sobrancelha');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Design + Henna de sobrancelha', 60.00, 45 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Design + Henna de sobrancelha');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Micropigmentacao de sobrancelha', 450.00, 120 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Micropigmentacao de sobrancelha');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Lash lifting', 120.00, 60 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Lash lifting');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Brow lamination', 100.00, 60 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Brow lamination');
INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) SELECT 'Remocao de cilios', 30.00, 20 WHERE NOT EXISTS (SELECT 1 FROM procedimento WHERE nome = 'Remocao de cilios');

-- ================================================
-- CLIENTES (guarda por nome)
-- ================================================
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Ana Beatriz Souza', '(11) 98765-4321', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Ana Beatriz Souza');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Camila Ferreira', '(11) 91234-5678', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Camila Ferreira');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Juliana Alves', '(11) 99876-1234', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Juliana Alves');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Beatriz Lima', '(11) 98111-2233', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Beatriz Lima');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Larissa Costa', '(11) 97222-3344', 'Alergia a cola de cilios comum - usar hipoalergenica' WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Larissa Costa');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Fernanda Rocha', '(11) 96333-4455', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Fernanda Rocha');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Patricia Gomes', '(11) 95444-5566', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Patricia Gomes');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Mariana Dias', '(11) 94555-6677', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Mariana Dias');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Rafaela Martins', '(11) 93666-7788', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Rafaela Martins');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Bianca Oliveira', '(11) 92777-8899', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Bianca Oliveira');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Carla Nogueira', '(11) 91888-9900', 'Prefere sempre volume russo' WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Carla Nogueira');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Debora Santos', '(11) 90999-0011', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Debora Santos');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Vanessa Pereira', '(11) 98123-4567', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Vanessa Pereira');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Leticia Ramos', '(11) 97234-5678', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Leticia Ramos');
INSERT INTO cliente (nome, telefone, observacoes) SELECT 'Amanda Cardoso', '(11) 96345-6789', NULL WHERE NOT EXISTS (SELECT 1 FROM cliente WHERE nome = 'Amanda Cardoso');

-- ================================================
-- AGENDAMENTOS (50) - guarda por cliente+procedimento+data_hora
-- ================================================
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 12, 1, '2026-07-22T09:30:00', 'CONCLUIDO', 180.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 12 AND procedimento_id = 1 AND data_hora = '2026-07-22T09:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 4, 5, '2026-07-23T15:30:00', 'CANCELADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 4 AND procedimento_id = 5 AND data_hora = '2026-07-23T15:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 15, 6, '2026-07-24T10:30:00', 'CONCLUIDO', 440.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 15 AND procedimento_id = 6 AND data_hora = '2026-07-24T10:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 7, 1, '2026-07-24T15:00:00', 'CONCLUIDO', 180.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 7 AND procedimento_id = 1 AND data_hora = '2026-07-24T15:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 7, 2, '2026-07-25T17:30:00', 'CONCLUIDO', 215.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 7 AND procedimento_id = 2 AND data_hora = '2026-07-25T17:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 3, 7, '2026-07-27T15:30:00', 'CONCLUIDO', 110.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 3 AND procedimento_id = 7 AND data_hora = '2026-07-27T15:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 5, 2, '2026-07-29T15:30:00', 'CONCLUIDO', 220.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 5 AND procedimento_id = 2 AND data_hora = '2026-07-29T15:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 5, 7, '2026-07-29T16:00:00', 'CANCELADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 5 AND procedimento_id = 7 AND data_hora = '2026-07-29T16:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 3, 2, '2026-07-30T10:30:00', 'CONCLUIDO', 230.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 3 AND procedimento_id = 2 AND data_hora = '2026-07-30T10:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 11, 8, '2026-07-30T11:00:00', 'CONCLUIDO', 100.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 11 AND procedimento_id = 8 AND data_hora = '2026-07-30T11:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 10, 5, '2026-07-30T14:00:00', 'CONCLUIDO', 60.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 10 AND procedimento_id = 5 AND data_hora = '2026-07-30T14:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 10, 1, '2026-07-30T14:30:00', 'CONCLUIDO', 200.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 10 AND procedimento_id = 1 AND data_hora = '2026-07-30T14:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 9, 9, '2026-07-30T16:00:00', 'CONCLUIDO', 40.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 9 AND procedimento_id = 9 AND data_hora = '2026-07-30T16:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 3, 8, '2026-08-01T13:30:00', 'CONCLUIDO', 120.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 3 AND procedimento_id = 8 AND data_hora = '2026-08-01T13:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 2, 7, '2026-08-03T09:30:00', 'CONCLUIDO', 115.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 2 AND procedimento_id = 7 AND data_hora = '2026-08-03T09:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 3, 4, '2026-08-03T11:00:00', 'CANCELADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 3 AND procedimento_id = 4 AND data_hora = '2026-08-03T11:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 5, 1, '2026-08-04T15:00:00', 'CONCLUIDO', 190.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 5 AND procedimento_id = 1 AND data_hora = '2026-08-04T15:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 14, 5, '2026-08-04T17:30:00', 'CONCLUIDO', 60.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 14 AND procedimento_id = 5 AND data_hora = '2026-08-04T17:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 8, 6, '2026-08-05T11:00:00', 'CONCLUIDO', 450.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 8 AND procedimento_id = 6 AND data_hora = '2026-08-05T11:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 8, 9, '2026-08-05T15:00:00', 'CONCLUIDO', 40.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 8 AND procedimento_id = 9 AND data_hora = '2026-08-05T15:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 15, 8, '2026-08-05T17:30:00', 'CONCLUIDO', 100.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 15 AND procedimento_id = 8 AND data_hora = '2026-08-05T17:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 15, 9, '2026-08-06T10:30:00', 'CONCLUIDO', 50.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 15 AND procedimento_id = 9 AND data_hora = '2026-08-06T10:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 10, 7, '2026-08-06T17:30:00', 'CONCLUIDO', 120.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 10 AND procedimento_id = 7 AND data_hora = '2026-08-06T17:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 4, 4, '2026-08-07T09:30:00', 'CONCLUIDO', 40.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 4 AND procedimento_id = 4 AND data_hora = '2026-08-07T09:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 2, 1, '2026-08-10T14:00:00', 'FALTOU', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 2 AND procedimento_id = 1 AND data_hora = '2026-08-10T14:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 4, 3, '2026-08-10T15:00:00', 'CONCLUIDO', 90.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 4 AND procedimento_id = 3 AND data_hora = '2026-08-10T15:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 2, 5, '2026-08-10T17:30:00', 'FALTOU', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 2 AND procedimento_id = 5 AND data_hora = '2026-08-10T17:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 5, 9, '2026-08-11T10:00:00', 'FALTOU', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 5 AND procedimento_id = 9 AND data_hora = '2026-08-11T10:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 11, 6, '2026-08-11T10:30:00', 'FALTOU', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 11 AND procedimento_id = 6 AND data_hora = '2026-08-11T10:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 4, 3, '2026-08-11T16:00:00', 'CONCLUIDO', 90.00 WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 4 AND procedimento_id = 3 AND data_hora = '2026-08-11T16:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 15, 9, '2026-08-11T16:30:00', 'CANCELADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 15 AND procedimento_id = 9 AND data_hora = '2026-08-11T16:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 2, 8, '2026-08-12T09:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 2 AND procedimento_id = 8 AND data_hora = '2026-08-12T09:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 12, 2, '2026-08-12T10:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 12 AND procedimento_id = 2 AND data_hora = '2026-08-12T10:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 4, 4, '2026-08-12T14:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 4 AND procedimento_id = 4 AND data_hora = '2026-08-12T14:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 8, 1, '2026-08-13T13:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 8 AND procedimento_id = 1 AND data_hora = '2026-08-13T13:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 1, 5, '2026-08-14T09:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 1 AND procedimento_id = 5 AND data_hora = '2026-08-14T09:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 8, 9, '2026-08-14T13:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 8 AND procedimento_id = 9 AND data_hora = '2026-08-14T13:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 15, 6, '2026-08-14T15:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 15 AND procedimento_id = 6 AND data_hora = '2026-08-14T15:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 9, 7, '2026-08-14T16:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 9 AND procedimento_id = 7 AND data_hora = '2026-08-14T16:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 9, 5, '2026-08-15T17:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 9 AND procedimento_id = 5 AND data_hora = '2026-08-15T17:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 9, 3, '2026-08-18T11:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 9 AND procedimento_id = 3 AND data_hora = '2026-08-18T11:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 4, 1, '2026-08-19T09:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 4 AND procedimento_id = 1 AND data_hora = '2026-08-19T09:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 3, 8, '2026-08-19T10:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 3 AND procedimento_id = 8 AND data_hora = '2026-08-19T10:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 6, 2, '2026-08-19T15:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 6 AND procedimento_id = 2 AND data_hora = '2026-08-19T15:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 3, 7, '2026-08-19T16:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 3 AND procedimento_id = 7 AND data_hora = '2026-08-19T16:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 7, 5, '2026-08-20T13:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 7 AND procedimento_id = 5 AND data_hora = '2026-08-20T13:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 13, 9, '2026-08-21T09:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 13 AND procedimento_id = 9 AND data_hora = '2026-08-21T09:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 11, 2, '2026-08-22T09:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 11 AND procedimento_id = 2 AND data_hora = '2026-08-22T09:00:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 14, 2, '2026-08-22T10:30:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 14 AND procedimento_id = 2 AND data_hora = '2026-08-22T10:30:00');
INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado) SELECT 2, 9, '2026-08-22T13:00:00', 'AGENDADO', NULL WHERE NOT EXISTS (SELECT 1 FROM agendamento WHERE cliente_id = 2 AND procedimento_id = 9 AND data_hora = '2026-08-22T13:00:00');
