-- ==========================================
-- CRIAÇÃO DAS TABELAS (DDL)
-- ==========================================

CREATE TABLE editora (
    id SERIAL PRIMARY KEY,
    nome TEXT NOT NULL
);

CREATE TABLE categoria (
    id SERIAL PRIMARY KEY,
    nome TEXT NOT NULL
);

CREATE TABLE autor (
    id SERIAL PRIMARY KEY,
    nome TEXT NOT NULL
);

CREATE TABLE livro (
    id SERIAL PRIMARY KEY,
    titulo TEXT NOT NULL,
    ano INTEGER NOT NULL,
    editora INTEGER REFERENCES editora(id),
    categoria INTEGER REFERENCES categoria(id)
);

CREATE TABLE livro_autor (
    id_livro INTEGER REFERENCES livro(id),
    id_autor INTEGER REFERENCES autor(id),
    PRIMARY KEY (id_livro, id_autor)
);

CREATE TABLE usuario (
    id SERIAL PRIMARY KEY,
    nome TEXT NOT NULL,
    tipo TEXT NOT NULL,
    email TEXT
);

CREATE TABLE funcionario (
    id SERIAL PRIMARY KEY,
    nome TEXT NOT NULL
);

CREATE TABLE emprestimo (
    id SERIAL PRIMARY KEY,
    data DATE NOT NULL,
    id_usuario INTEGER REFERENCES usuario(id),
    id_funcionario INTEGER REFERENCES funcionario(id)
);

CREATE TABLE emprestimo_livro (
    id_emprestimo INTEGER REFERENCES emprestimo(id),
    id_livro INTEGER REFERENCES livro(id),
    PRIMARY KEY (id_emprestimo, id_livro)
);

CREATE TABLE devolucao (
    id SERIAL PRIMARY KEY,
    data DATE NOT NULL,
    id_emprestimo INTEGER REFERENCES emprestimo(id)
);

-- ==========================================
-- CONSULTAS SQL AVANÇADAS
-- ==========================================

-- Consulta 1: Quantidade de livros emprestados por usuário
SELECT u.nome AS usuario, COUNT(el.id_livro) AS total_livros_emprestados
FROM usuario u
JOIN emprestimo e ON u.id = e.id_usuario
JOIN emprestimo_livro el ON e.id = el.id_emprestimo
GROUP BY u.nome
ORDER BY total_livros_emprestados DESC;

-- Consulta 2: Títulos dos livros e nomes dos autores
SELECT l.titulo, a.nome AS autor
FROM livro l
JOIN livro_autor la ON l.id = la.id_livro
JOIN autor a ON la.id_autor = a.id
ORDER BY l.titulo;

-- Consulta 3: Total de empréstimos por funcionário
SELECT f.nome AS funcionario, COUNT(e.id) AS total_emprestimos
FROM funcionario f
LEFT JOIN emprestimo e ON f.id = e.id_funcionario
GROUP BY f.nome
ORDER BY total_emprestimos DESC;
