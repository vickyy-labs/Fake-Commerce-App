
# FakeCommerceApp — Architecture, Hibernate, Annotations & Git Notes

## 1. Project Overview
`FakeCommerceApp` is a Spring Boot + Gradle application under `com.example.FakeCommerceApp`. Its schema layer models `Category` and `Product` extending a shared `BaseEntity` (`schema` package), paired with controller, service, and repository layers.

## 2. MVC & Layered Flow
1. **HTTP Request** hits a Spring MVC controller (`@RestController` / `@RequestMapping`).
2. **Parameter Binding** extracts URI segments (`@PathVariable`) and JSON payloads (`@RequestBody` via Jackson).
3. **Service Layer** enforces business rules, validation, and transaction boundaries (`@Transactional`).
4. **Repository Layer** (Spring Data JPA / `CategoryRepository`) translates operations into JPA/Hibernate persistence calls.
5. **Hibernate / JDBC** manages the SQL connection pool, dirty checking, SQL generation, and result mapping.
6. **HTTP Response** serializes the returned entity/DTO back to JSON.

### Practical Rule for Request Data
- **Identity in URL (`@PathVariable`)**, **payload in body (`@RequestBody`)**.
- Keep a single **source of truth** for `id` on updates (`PUT /{id}`): prefer `@PathVariable` over any `id` inside the JSON body so you don't accidentally overwrite the wrong record.

## 3. Datasource & `application.yml` Configuration
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/fake_commerce?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
    username: root
    password: DB_PASSWORD
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true