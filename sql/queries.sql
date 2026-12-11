CREATE DATABASE IF NOT EXISTS biblioteca_jogos;

USE biblioteca_jogos;

CREATE TABLE IF NOT EXISTS plataformas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    fabricante VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS jogos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL UNIQUE,
    genero VARCHAR(80) NOT NULL,
    ano_lancamento INT NOT NULL,
    horas_jogadas DOUBLE NOT NULL DEFAULT 0,
    plataforma_id INT NOT NULL,
    CONSTRAINT fk_jogos_plataforma
        FOREIGN KEY (plataforma_id) REFERENCES plataformas(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

INSERT INTO plataformas (nome, fabricante) VALUES
    ('PC', 'Multiplos'),
    ('PS4', 'Sony'),
    ('Switch', 'Nintendo');

INSERT INTO jogos (nome, genero, ano_lancamento, horas_jogadas, plataforma_id) VALUES
    ('The Witcher 3', 'RPG', 2015, 120.5, 1),
    ('Minecraft', 'Sandbox', 2011, 300.0, 1),
    ('God of War', 'Acao', 2018, 45.0, 2),
    ('Hollow Knight', 'Metroidvania', 2017, 60.0, 3),
    ('Portal 2', 'Puzzle', 2011, 80.0, 1);
