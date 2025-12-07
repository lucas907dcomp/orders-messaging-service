# 🚀 Orders Messaging Microservice

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-Enabled-FF6600?style=for-the-badge&logo=rabbitmq&logoColor=white)
![Postgres](https://img.shields.io/badge/PostgreSQL-15-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)

---

## 📄 Sobre o Projeto

Microsserviço de alto desempenho desenvolvido para **processamento assíncrono de pedidos**.

Diferente de APIs tradicionais que prendem o cliente esperando o processamento, este serviço adota uma **Arquitetura Orientada a Eventos (EDA)**. A API recebe o pedido, garante a entrega para uma fila de mensagens (RabbitMQ) e libera o cliente imediatamente, garantindo **alta disponibilidade** e **resiliência** mesmo em picos de tráfego.

---

## 🏛️ Arquitetura do Fluxo

O fluxo foi desenhado para desacoplar a recepção do pedido do seu processamento pesado.

```mermaid
sequenceDiagram
    participant Cliente
    participant API (Controller)
    participant Producer
    participant RabbitMQ (Exchange/Queue)
    participant Consumer (Listener)
    participant Banco (PostgreSQL)
    
    Cliente->>API: POST /v1/orders (JSON)
    API->>Producer: Valida e encaminha evento
    Producer->>RabbitMQ: Publica mensagem (OrderCreatedEvent)
    RabbitMQ-->>Producer: Ack (Recebido)
    Producer-->>API: Sucesso
    API-->>Cliente: 202 Accepted (Processando...)
    
    note right of RabbitMQ: Fluxo Assíncrono (Background)
    
    RabbitMQ->>Consumer: Push da mensagem
    Consumer->>Banco: Salva Pedido (Persistência)
    Consumer->>Consumer: Gera Logs Estruturados (JSON)
```
## ⚙️ Funcionalidades Enterprise
- ✔️ **Mensageria Assíncrona:** Uso de Exchanges e Filas com RabbitMQ.
- ✔️ **Conversão Automática:** Serialização/Deserialização de objetos Java para JSON nas filas.
- ✔️ **Persistência Robusta:** PostgreSQL com Spring Data JPA.
- ✔️ **Logs Estruturados:** Formato JSON pronto para ingestão em Datadog/ElasticSearch.
- ✔️ **Documentação Viva:** Swagger UI (OpenAPI) acessível.
- ✔️ **Infraestrutura como Código:** Docker Compose para subir banco e broker com um comando.
- ✔️ **Qualidade de Código:** Testes Unitários com JUnit 5 e Mockito.

---

## 🛠 Tecnologias

- **Java 21** (LTS Moderno)
- **Spring Boot 3.5.x**
- **Spring AMQP** (RabbitMQ)
- **Spring Data JPA** (Hibernate)
- **PostgreSQL Driver**
- **Docker & Docker Compose**
- **Lombok**
- **SpringDoc OpenAPI** (Swagger)
- **Logstash Logback Encoder**

---

## 🚀 Como Rodar

### 1️⃣ Pré-requisitos
* Docker e Docker Compose instalados.
* Java 21 (apenas para rodar localmente sem Docker, opcional).

### 2️⃣ Subir a Infraestrutura (RabbitMQ + Postgres)

```bash
  docker-compose up -d
```

*Aguarde cerca de 10 segundos para os containers inicializarem.*

### 3️⃣ Executar a Aplicação
```bash
  ./mvnw clean spring-boot:run
```

A aplicação estará disponível em: **http://localhost:8080**

---

## 🔌 Endpoints & Documentação

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| **POST** | `/v1/orders` | Recebe um novo pedido e envia para processamento. |
| **GET** | `/swagger-ui/index.html` | Interface visual da documentação da API. |
| **GET** | `/actuator/health` | Verifica a saúde da aplicação e conexões. |

---

## 🧪 Testando (cURL)

Envie um pedido para ver o fluxo completo (API -> Fila -> Banco):

```bash
  curl -X POST http://localhost:8080/v1/orders \
    -H "Content-Type: application/json" \
    -d '{
      "customerId": 101,
      "totalAmount": 550.00,
      "items": [
        { "productName": "Monitor 4K", "quantity": 1, "price": 550.00 }
      ]
    }'
```

### 📊 Exemplo de Log Gerado (JSON)
O sistema gera logs prontos para observabilidade:

```json
{
  "@timestamp": "2025-12-07T14:35:00.123",
  "message": "Pedido salvo no banco com sucesso! ID: 1",
  "level": "INFO",
  "logger_name": "dev.lucasaragao.ordersmessagingservice.listener.OrderListener"
}
```

---

## 👨‍💻 Autor

**Lucas Aragão** — Backend Developer (Java / Spring)  
📩 [LinkedIn](https://linkedin.com/in/seu-linkedin) • [GitHub](https://github.com/lucas907dcomp)