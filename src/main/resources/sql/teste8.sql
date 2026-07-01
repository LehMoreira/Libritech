EXPLAIN SELECT * FROM livro WHERE titulo = 'Clean Code';
CREATE INDEX idx_livro_titulo ON livro(titulo);