First Spring Boot Project — E-Commerce Web Application

***Overview

This is a full-featured E-Commerce Web Application developed using Spring Boot.
The system manages customers, products, carts, and admin operations, providing a smooth experience for both users and administrators.

*** Features

# Customer Module

Customer Registration and Login

View all available products

Add or remove products from the cart

View cart details and total amount

# Product Module

Add new products

Update and delete existing products

View all product details

# Admin Module

Admin login authentication

Manage customers and products

View all registered customers and their activity

# Exception Handling

Custom exception handling with a Global Exception Handler for clean error messages

 Tech Stack
Category	 Technology Used
Backend	   Spring Boot (Spring Web MVC, Spring Data JPA)
Frontend	 HTML, CSS, Thymeleaf
Database	 MySQL
IDE	Eclipse / VS Code
Build Tool	Maven
Language	Java
🗂️ Project Structure
src
 ├── main
 │   ├── java
 │   │   └── com.firstspringboot
 │   │        ├── controller
 │   │        ├── entity
 │   │        ├── repository
 │   │        ├── service
 │   │        ├── exception
 │   │        └── config
 │   └── resources
 │        ├── static (CSS files)
 │        └── templates (HTML files)
 └── test

⚡ How to Run the Project

Clone the repository

git clone https://github.com/maha4816/First_Spring_Boot_Project.git


Open the project in Eclipse or VS Code.

Create a MySQL database (e.g., ecommerce_db).

Update your database credentials in application.properties.

Run the project using:

Run As → Spring Boot App (in Eclipse), or

mvn spring-boot:run (in terminal).

Open browser and visit → http://localhost:8080/

🧾 Example Pages

Customer Registration

Customer Login

Product Management (Admin)

Cart Details Page

All Product Details

💡 Future Enhancements

Add payment gateway integration

Implement user authentication with JWT or Spring Security

Add product image upload feature

👩‍💻 Author

 Mahalakshmi N

Aspiring Java Full Stack Developer passionate about building efficient and user-friendly web applications.
