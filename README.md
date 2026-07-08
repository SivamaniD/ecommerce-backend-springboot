# E-Commerce Backend API

## Project Overview

This project is a secure RESTful E-Commerce Backend developed using Spring Boot. It provides authentication using JWT, role-based authorization with Spring Security, product management, shopping cart functionality, and order management.

The project follows a layered architecture using Controllers, Services, Repositories, DTOs, and Entities.

---

## Features

### Authentication

- User Registration
- User Login
- JWT Authentication
- BCrypt Password Encryption
- Role-Based Authorization (USER / ADMIN)

### Product Management

- Add Product
- View All Products
- Get Product by ID
- Update Product
- Delete Product

### Shopping Cart

- Add Product to Cart
- View Cart
- Remove Product from Cart

### Order Management

- Place Order
- View Orders
- Cancel Order
- Automatic Product Stock Update

---

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Postman
- Git
- GitHub

---

## Project Structure

```
src
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── config
└── resources
```

---

## Authentication Flow

```
User Registration
        │
        ▼
Password Encrypted using BCrypt
        │
        ▼
User Login
        │
        ▼
JWT Token Generated
        │
        ▼
Access Protected APIs
```

---

## API Endpoints

### User

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /users/register | Register User |
| POST | /users/login | Login User |
| GET | /users | Get All Users |

### Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /products | Add Product |
| GET | /products | Get All Products |
| GET | /products/{id} | Get Product By ID |
| PUT | /products/{id} | Update Product |
| DELETE | /products/{id} | Delete Product |

### Cart

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /cart/add | Add Product to Cart |
| GET | /cart | View Cart |
| DELETE | /cart/{id} | Remove Product from Cart |

### Orders

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /orders/place | Place Order |
| GET | /orders | View Orders |
| DELETE | /orders/{id} | Cancel Order |

---

## Database

This project uses the H2 Database.

Tables:

- Users
- Products
- Cart
- Orders

---

## Security

- JWT Authentication
- Spring Security
- BCrypt Password Encoding
- Role-Based Authorization

---

## How to Run the Project

### Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/ecommerce-backend-springboot.git
```

### Navigate to the Project

```bash
cd ecommerce-backend-springboot
```

### Run the Application

```bash
mvn spring-boot:run
```

or run `EcommerceApplication.java` directly from your IDE.

The application will start at:

```
http://localhost:8080
```

---

## Testing the APIs

Use Postman to test the REST APIs.

For secured endpoints, include the JWT token in the Authorization header.

```
Authorization: Bearer <your_jwt_token>
```

---

## Screenshots

Add screenshots of the following:

- User Registration
- User Login
- Product Management
- Shopping Cart
- Order Management
- H2 Database

---

## Future Enhancements

- Product Categories
- Product Search
- Pagination and Sorting
- Checkout Module
- Payment Integration
- Wishlist
- Product Reviews
- Swagger Documentation
- Docker Support
- Deployment

---

## Author

**Sivamani D**

GitHub: https://github.com/YOUR_USERNAME

LinkedIn: https://www.linkedin.com/in/YOUR_LINKEDIN

---

## License

This project is developed for learning purposes and portfolio demonstration.
