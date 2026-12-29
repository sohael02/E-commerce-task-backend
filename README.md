# E-commerce task backend

Spring Boot backend implementation for the FakeStore product CRUD task.

## Student Details

- Name: Shaik Sohael
- Registration Number: AP23110020003

## Task Information

Sir instructed that the supplied FakeStore API product data is to be used only. The project loads the 20 supplied products into an H2 database on startup.

## Features

- Create, get all, get by ID, update, and delete products
- Pagination and sorting using Spring Data JPA
- `@Valid` and Bean Validation annotations
- Custom `ProductNotFoundException`
- `GlobalExceptionHandler`
- Appropriate HTTP status codes
- H2 in-memory database

## Run

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080/api/products`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create product |
| GET | `/api/products` | Get paginated products |
| GET | `/api/products/{id}` | Get product by ID |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

Example pagination: `/api/products?page=0&size=5&sortBy=title`
