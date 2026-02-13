# estudoMensageria

API separada para consumir mensagens de ordens da fila RabbitMQ.

## Stack
- Java 21
- Spring Boot 4.0.2
- RabbitMQ (spring-boot-starter-amqp)

## Queue
Consome por padrao a fila:
- `order.created.queue`

Pode alterar em `application.properties`:
- `app.rabbitmq.order-created-queue`

## Run
```bash
./mvnw spring-boot:run
```

A API sobe na porta `8081`.

## Endpoints
- `GET /api/messages/orders` -> retorna as mensagens consumidas em memoria
- `GET /api/messages/orders/count` -> total consumido em memoria

## Proximo passo sugerido
Substituir o armazenamento em memoria (`OrderMessageService`) por persistencia em banco ou chamada para outro servico.
