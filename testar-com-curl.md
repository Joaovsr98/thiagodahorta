# Testando a API com curl

Com o servidor no ar, abra outro terminal e experimente cada verbo. A opção `-i` mostra o status e os cabeçalhos da resposta, que são parte da lição.

## Listar todos os pratos (GET, espera 200)

```
curl -i http://localhost:8080/pratos
```

## Buscar um prato pelo id (GET, espera 200)

```
curl -i http://localhost:8080/pratos/1
```

## Buscar um prato que não existe (GET, espera 404)

```
curl -i http://localhost:8080/pratos/9999
```

## Criar um prato (POST, espera 201)

```
curl -i -X POST http://localhost:8080/pratos \
  -H "Content-Type: application/json" \
  -d '{"nome":"Bowl Proteico","descricao":"Ovos, batata doce e folhas","preco":36.00,"disponivel":true,"categoriaId":1}'
```

## Atualizar um prato (PUT, espera 200 ou 404)

```
curl -i -X PUT http://localhost:8080/pratos/1 \
  -H "Content-Type: application/json" \
  -d '{"nome":"Bowl Vegano","descricao":"Versao atualizada","preco":33.50,"disponivel":true,"categoriaId":1}'
```

## Remover um prato (DELETE, espera 204 ou 404)

```
curl -i -X DELETE http://localhost:8080/pratos/1
```

## Enviar um id invalido (espera 400)

```
curl -i http://localhost:8080/pratos/abc
```
