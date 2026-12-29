# E-commerce Task Backend

Name: Shaik Sohael

Registration Number: AP23110020003

## About

This is my Spring Boot backend project for the FakeStore API task. Sir told us to use the given product data only. The application loads the 20 products into H2 database when it starts.

The project has product CRUD operations, pagination and basic validation.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven

## How to run

Open the project in VS Code or Eclipse and run:

mvn spring-boot:run

Server: http://localhost:8080

## APIs

POST /products

GET /products

GET /products/pagination?page=0&size=5

GET /products/{id}

PUT /products/{id}

DELETE /products/{id}

## Postman testing

1. POST method can be used to add a product.
2. GET all method can be used with page and size values.
3. GET by ID can be used to get one product.
4. PUT method can be used to change product details.
5. DELETE method can be used to delete a product.

The project was tested by running the application and checking the APIs in Postman.
