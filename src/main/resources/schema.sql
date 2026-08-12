-- Amanda Lash - esquema do banco (SQLite)
-- Todos os comandos sao idempotentes (seguros de rodar a cada start da aplicacao)

PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS cliente (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    nome        TEXT    NOT NULL,
    telefone    TEXT,
    observacoes TEXT
);

CREATE TABLE IF NOT EXISTS procedimento (
    id               INTEGER PRIMARY KEY AUTOINCREMENT,
    nome             TEXT    NOT NULL,
    valor_padrao     REAL    NOT NULL,
    duracao_minutos  INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS agendamento (
    id               INTEGER PRIMARY KEY AUTOINCREMENT,
    cliente_id       INTEGER NOT NULL REFERENCES cliente(id),
    procedimento_id  INTEGER NOT NULL REFERENCES procedimento(id),
    data_hora        TEXT    NOT NULL,               -- formato ISO: yyyy-MM-dd'T'HH:mm
    status           TEXT    NOT NULL DEFAULT 'AGENDADO', -- AGENDADO, CONCLUIDO, CANCELADO, FALTOU
    valor_cobrado    REAL,
    observacoes      TEXT
);

CREATE INDEX IF NOT EXISTS idx_agendamento_data ON agendamento(data_hora);
CREATE INDEX IF NOT EXISTS idx_agendamento_cliente ON agendamento(cliente_id);
CREATE INDEX IF NOT EXISTS idx_agendamento_procedimento ON agendamento(procedimento_id);
