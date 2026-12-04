# Perfume Store E-Commerce Web Application

## 📖 Overview
Perfume Store is a full-stack e-commerce web application designed to provide customers with a seamless online shopping experience for purchasing perfumes. The platform enables users to browse products, search and filter fragrances, manage shopping carts, and place orders efficiently. It also includes administrative features for product and inventory management.

## 🚀 Technologies Used

### Backend
- Spring Boot
- Spring Data JPA
- RESTful APIs
- Maven

### Frontend
- React.js
- TypeScript
- Thymeleaf

### Database
- Microsoft SQL Server

## ✨ Features

### Customer Features
- User registration and login
- Browse perfume catalog
- Product search and filtering
- View product details
- Add products to cart
- Update cart quantities
- Checkout and place orders
- Order history tracking

### Admin Features
- Manage products
- Manage inventory
- Update product information
- View customer orders

## 🏗️ System Architecture

The application follows a layered architecture:

```
Frontend (React + TypeScript + Thymeleaf)
                |
            REST API
                |
        Spring Boot Backend
                |
        Spring Data JPA
                |
        SQL Server Database
```

## 📂 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com.perfumestore/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── repository/
│   │       ├── model/
│   │       └── config/
│   ├── resources/
│   │   ├── templates/
│   │   ├── static/
│   │   └── application.properties
│   └── frontend/
│       ├── src/
│       ├── components/
│       └── pages/
```

## 💾 Database
Microsoft SQL Server is used for persistent data storage, including:

- Users
- Products
- Categories
- Shopping Cart
- Orders
- Order Details
- Inventory

## 🎯 Objectives
The primary goal of this project is to demonstrate the development of a modern e-commerce platform using Spring Boot, React, TypeScript, Thymeleaf, and SQL Server. The application showcases full-stack development practices, REST API integration, database management, and responsive user interface design.

## 👨‍💻 Author
Developed as a full-stack web application project using Spring Boot, React, TypeScript, Thymeleaf, and Microsoft SQL Server.
