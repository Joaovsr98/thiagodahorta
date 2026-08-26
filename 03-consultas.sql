-- DaHorta : Capitulo 03
-- SQL essencial sobre o cardapio. Rode depois de criar o esquema e os dados.
--
--   mysql -u root -p < 03-consultas.sql

USE dahorta;

-- READ: ler todos os pratos.
SELECT * FROM produto;

-- WHERE + ORDER BY: pratos disponiveis, do mais barato ao mais caro.
SELECT nome, preco
FROM produto
WHERE disponivel = TRUE
ORDER BY preco ASC;

-- LIKE: a busca do cardapio por parte do nome.
SELECT nome, preco
FROM produto
WHERE nome LIKE '%Bowl%';

-- JOIN: cada prato com o nome da sua categoria.
SELECT p.nome AS prato, p.preco, c.nome AS categoria
FROM produto p
JOIN categoria c ON p.categoria_id = c.id
ORDER BY c.nome, p.nome;

-- Agregacao: quantos pratos e o preco medio por categoria.
SELECT c.nome AS categoria, COUNT(*) AS qtd, AVG(p.preco) AS preco_medio
FROM produto p
JOIN categoria c ON p.categoria_id = c.id
GROUP BY c.nome;

-- UPDATE: tirar um prato do ar (regra RF-12: indisponivel nao se vende).
UPDATE produto SET disponivel = FALSE WHERE nome = 'Suco Verde';

-- DELETE: remover um prato do cardapio.
DELETE FROM produto WHERE nome = 'Pudim de Chia';

-- Indice em acao: o EXPLAIN mostra como o MySQL planeja a busca.
-- Compare o plano de uma coluna com indice e de uma sem.
EXPLAIN SELECT nome FROM produto WHERE categoria_id = 1;
