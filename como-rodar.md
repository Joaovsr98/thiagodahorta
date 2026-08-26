# Como rodar a API do Capítulo 04

A API é Java puro, mas precisa de uma peça externa: o driver JDBC do MySQL, que é o tradutor entre o Java e o banco. Ele não vem dentro do JDK.

## 1. Baixar o driver JDBC do MySQL

Baixe o arquivo `mysql-connector-j-X.Y.Z.jar` (o "MySQL Connector/J") e coloque-o na mesma pasta do código. Sem framework e sem Maven, nós mesmos cuidamos do classpath.

## 2. Garantir que o banco existe

O esquema e os dados são os do Capítulo 03. Rode antes, se ainda não rodou:

```
mysql -u root -p < 01-schema-cardapio.sql
mysql -u root -p < 02-dados-exemplo.sql
```

E ajuste o usuário e a senha em `Conexao.java`.

## 3. Compilar (com o driver no classpath)

No Linux ou macOS:

```
javac -cp ".:mysql-connector-j-9.0.0.jar" *.java
```

No Windows (troca o dois-pontos por ponto e vírgula):

```
javac -cp ".;mysql-connector-j-9.0.0.jar" *.java
```

## 4. Rodar o servidor

Linux ou macOS:

```
java -cp ".:mysql-connector-j-9.0.0.jar" ServidorDaHorta
```

Windows:

```
java -cp ".;mysql-connector-j-9.0.0.jar" ServidorDaHorta
```

Se aparecer "DaHorta API no ar em http://localhost:8080/pratos", está funcionando. Abra esse endereço no navegador para ver a lista de pratos em JSON, ou use os testes em `testar-com-curl.md`.
