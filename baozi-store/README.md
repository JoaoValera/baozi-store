# Baozi Store
API REST acadêmica em Java 17, Spring Boot, Spring Data JPA e H2.

## Executar
Instale JDK 17 e Maven. Na pasta do pom.xml execute `mvn spring-boot:run`. Alternativamente abra a pasta no VS Code com Extension Pack for Java e execute BaoziApplication.java.

## Testar
Importe Baozi.postman_collection.json no Postman. O nome do cliente deve corresponder ao estudo de caso. Execute as requisições na ordem da coleção, uma por vez, capturando as telas. Os IDs são guardados automaticamente após cada POST bem-sucedido. DELETE deve ser feito na ordem pedido, produto, cliente.

## Endpoints
Para /clientes, /produtos e /pedidos: POST, GET, GET /{id}, DELETE /{id}. Banco H2 persistente em data/baozi.
