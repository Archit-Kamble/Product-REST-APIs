# Product-REST-APIs (Spring Boot)
![CI](https://github.com/Archit-Kamble/Product-REST-APIs/actions/workflows/ci.yml/badge.svg)

A small learning project to practise layered REST API design in Java with Spring Boot.

## What it does
- `GET /products/{id}`: returns the product name (200) or 404.
- `POST /products/{id}`: adds a product (201); 409 if the id exists; 400 for blank or over-long names.
- `PUT /products/{id}`: updates a product (200); 404 if missing; 400 for blank or over-long names.
- `DELETE /products/{id}`: removes a product (200) or 404.

## Design
- `ProductController`: HTTP layer (status codes, request/response).
- `ProductServices`: business rules (blank check, maximum name length of 50).
- `PostResult`: an enum for service outcomes instead of magic strings.
- Constructor dependency injection between controller and service.

## Limits (honest)
- Data is held in an in-memory `HashMap`, so it is lost on restart. No database yet.
- No automated tests yet; behaviour was checked by hand with `curl`.

## Run
```
./mvnw spring-boot:run
curl -i localhost:8080/products/1
curl -i -X PUT localhost:8080/products/1 -H "Content-Type: text/plain" -d "Mocha"
```

## Next
Bean Validation (`@Valid`), MySQL/PostgreSQL with JPA, JUnit and MockMvc tests.
