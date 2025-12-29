# Transaction Service – Quarkus

Microservicio desarrollado con **Quarkus**.

---

## Arquitectura

- Microservicio independiente
- Exposición de endpoints REST
- Seguridad basada en **JWT (RS256)**
- Observabilidad con **Health Checks** y **Métricas Prometheus**
- Persistencia con **Hibernate ORM + Panache**

---

## Tecnologías

- Java 21
- Quarkus
- Hibernate ORM with Panache
- SmallRye JWT
- MicroProfile Metrics
- PostgreSQL
- Maven

---

## Funcionalidad Implementada (RF3)

## Endpoints Disponibles

### Realizar transferencia entre cuentas
```http
POST http://localhost:8080/transfer
Header
Content-Type: application/json
Request Body
{
  "fromAccount": "988779944",
  "toAccount": "222555555",
  "amount": 50
}
```