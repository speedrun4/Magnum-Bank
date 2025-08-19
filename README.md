# Magnum Bank - Integração FIPE

## Descrição
Projeto de integração entre APIs Java (Quarkus) para consulta, processamento e persistência de dados de veículos via serviço FIPE, utilizando RabbitMQ, PostgreSQL, Redis e autenticação JWT.

## Tecnologias
- Java 17
- Quarkus
- PostgreSQL
- RabbitMQ
- Redis
- JWT
- Swagger/OpenAPI
- Docker/Docker Compose

## Estrutura
- **API-1**: Endpoints REST, carga inicial FIPE, envio para fila, cache, autenticação.
- **API-2**: Consome fila, integra FIPE, persiste dados.

## Como executar
1. Instale Docker e Docker Compose.
2. Execute:
   ```
   docker-compose up --build
   ```
3. APIs disponíveis:
   - API-1: http://localhost:8080
   - RabbitMQ: http://localhost:15672 (usuário/senha: guest/guest)
   - PostgreSQL: localhost:5432 (usuário/senha: postgres/postgres)
   - Redis: localhost:6379

## Endpoints principais (API-1)

### Carga inicial das marcas FIPE
```
POST /marcas/carga-inicial
Authorization: Bearer <token>
```

### Listar marcas
```
GET /marcas
Authorization: Bearer <token>
```

### Buscar veículos por marca
```
GET /marcas/veiculos?marca=Fiat
Authorization: Bearer <token>
```

### Atualizar modelo/observações do veículo
```
PUT /marcas/veiculos/{id}
Authorization: Bearer <token>
Content-Type: application/json
{
  "modelo": { "id": 2 },
  "observacoes": "Novo modelo"
}
```

## Autenticação
Todos os endpoints exigem JWT:
```
Authorization: Bearer <token>
```
Exemplo de token para admin:
```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJhZG1pbiIsInJvbGVzIjpbImFkbWluIl0sImV4cCI6NDc5OTY4NDAwMH0.2QwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQwQw
```

## Swagger/OpenAPI
Acesse a documentação dos endpoints em:
```
http://localhost:8080/q/swagger-ui
```

## Testes
Para rodar os testes automatizados:
```
./mvnw test
```

## Observações
- O ambiente é totalmente orquestrado via Docker Compose.
- API-2 consome marcas da fila, busca modelos/códigos na FIPE e salva no banco.
- O cache Redis otimiza consultas de veículos.
- O projeto segue boas práticas de arquitetura e engenharia de software.

