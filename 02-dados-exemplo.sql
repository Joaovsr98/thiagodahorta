-- DaHorta : Capitulo 03
-- Dados de exemplo para o cardapio. Rode depois do 01-schema-cardapio.sql.
--
--   mysql -u root -p < 02-dados-exemplo.sql

USE dahorta;

-- As categorias nascem com id 1, 2 e 3 (na ordem do INSERT).
INSERT INTO categoria (nome) VALUES
  ('Bowls'),
  ('Sucos'),
  ('Sobremesas');

-- Os produtos apontam para a categoria pelo categoria_id.
INSERT INTO produto (nome, descricao, preco, categoria_id) VALUES
  ('Bowl Vegano',    'Grao de bico, quinoa e legumes',            32.00, 1),
  ('Bowl de Frango', 'Frango grelhado, arroz integral e brocolis', 34.00, 1),
  ('Suco Verde',     'Couve, maca e limao',                        11.00, 2),
  ('Pudim de Chia',  'Leite vegetal e frutas',                     18.00, 3);

SELECT * FROM produto;
