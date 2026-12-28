CREATE DATABASE IF NOT EXISTS escola;
USE escola;

CREATE TABLE IF NOT EXISTS pessoa (
    matricula VARCHAR(20)  PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    email     VARCHAR(100),
    senha     VARCHAR(100) NOT NULL,
    cargo     VARCHAR(50),
    turma     VARCHAR(50),
    setor     VARCHAR(50)
);

-- usuario de exemplo para conseguir fazer o primeiro login
INSERT INTO pessoa VALUES ('001', 'Admin', 'admin@escola.com', '123', 'Coordenador', '', 'Secretaria');
