# Spring Security 6
Simple Authentication using JWT

## Project Requirements / Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Lombok
- PostgreSQL
- Hibernate ORM
- Maven 3.9.x
- JWT

## Run Locally
Clone the project

```bash
  git clone https://github.com/mirfanbp/spring-security-6.git
```

Go to the project directory
```bash
  cd spring-security-6
```

Configure Database
```bash
  CREATE DATABASE spring_test
```

Update `application.yml`
```yml
    spring:
      datasource:
        url: jdbc:postgresql://localhost:5432/spring_test
        username: postgres
        password: your_password
```

Run the Application
```bash
  mvn spring-boot:run
```

## System Architecture
```bash
  Controller → Service → Repository → Database
```
### Main Features

- Register
- Login
- Get Product
- Add Product