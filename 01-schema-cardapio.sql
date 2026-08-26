-- DaHorta : Capitulo 03
-- Esquema do cardapio: as tabelas categoria e produto.
-- Esta e a primeira modelagem de verdade do projeto. Substitui o rascunho
-- descartavel do Capitulo 01.
--
-- Como rodar:
--   mysql -u root -p < 01-schema-cardapio.sql

CREATE DATABASE IF NOT EXISTS dahorta;
USE dahorta;

-- Uma categoria agrupa varios produtos (Bowls, Sucos, Sobremesas).
CREATE TABLE IF NOT EXISTS categoria (
  id   INT AUTO_INCREMENT PRIMARY KEY,   -- chave primaria: identifica cada linha
  nome VARCHAR(80) NOT NULL UNIQUE       -- nao pode ser nulo nem repetido
);

-- Um produto e um prato do cardapio. Pertence a uma categoria.
CREATE TABLE IF NOT EXISTS produto (
  id           INT AUTO_INCREMENT PRIMARY KEY,
  nome         VARCHAR(120) NOT NULL,
  descricao    VARCHAR(255),
  preco        DECIMAL(10,2) NOT NULL,        -- DECIMAL para dinheiro, nunca FLOAT
  disponivel   BOOLEAN NOT NULL DEFAULT TRUE, -- DEFAULT: valor automatico
  categoria_id INT NOT NULL,                  -- chave estrangeira

  CONSTRAINT fk_produto_categoria
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

-- Indices: aceleram as buscas mais frequentes do cardapio.
CREATE INDEX idx_produto_categoria ON produto (categoria_id);
CREATE INDEX idx_produto_nome ON produto (nome);
