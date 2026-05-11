# YAB API

API REST construída com [NestJS](https://nestjs.com/) e MongoDB.

## Requisitos

- [Docker](https://www.docker.com/) e Docker Compose instalados

## Como executar

```bash
docker-compose up -d
```

Isso irá subir dois containers:

- **yab-api** — API NestJS disponível em `http://localhost:3000`
- **yab-mongodb** — MongoDB disponível na porta `27017`

O banco de dados é populado automaticamente com 1000 produtos na primeira inicialização.

## Parar os containers

```bash
docker-compose down
```
