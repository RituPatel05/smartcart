# 🛒 SmartCart — Full-Stack E-Commerce Web Application

SmartCart is a full-stack e-commerce web application built with **Java, Spring Boot, Spring MVC, Spring Data JPA, Spring Security, Thymeleaf, and MySQL**. It supports a complete shopping flow — browsing products, cart management, checkout, and order tracking — along with a role-protected Admin panel for managing categories, subcategories, products, and orders.

---

## ✨ Features

### Customer Features
- User registration and login (secured with Spring Security + BCrypt password hashing)
- Browse products by category with search and pagination
- Product detail pages with stock status
- Shopping cart (add, update quantity, remove items)
- Checkout with Cash on Delivery
- Order history with real-time order status tracking
- Profile management (update name, change password)

### Admin Features
- Role-based access control (Admin vs Customer)
- Category and SubCategory management (CRUD)
- Product management (CRUD) with image upload
- Order management with status updates (Pending → Shipped → Delivered)
- Admin dashboard with key business metrics (total products, orders, revenue)

### Technical Highlights
- Clean layered architecture: Controller → Service → Repository → Entity
- Entity relationships modeled with JPA (`@ManyToOne`, `@OneToMany`, `@OneToOne`)
- Server-side pagination and search using Spring Data JPA's `Pageable`
- Global exception handling with custom error pages (404, 403, 500)
- Form validation using Jakarta Bean Validation
- Dynamic, role-aware UI using Thymeleaf + Spring Security integration
- Cascading dropdowns (Category → SubCategory) using AJAX

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot, Spring MVC |
| Data Access | Spring Data JPA (Hibernate) |
| Security | Spring Security, BCrypt |
| Templating | Thymeleaf |
| Database | MySQL |
| Build Tool | Maven |
| Frontend | HTML, CSS, Bootstrap, JavaScript |

---

## 📂 Project Structure

```
src/main/java/com/smartcart
 ├── controller     → Handles HTTP requests
 ├── service        → Business logic (interfaces + impl)
 ├── repository     → Spring Data JPA repositories
 ├── entity         → JPA entities (database tables)
 ├── security       → Spring Security user details
 ├── config         → Security & web configuration
 ├── exception      → Global exception handling
 └── util           → Helper classes (file upload, etc.)

src/main/resources
 ├── templates      → Thymeleaf HTML views
 ├── static/css     → Custom stylesheet
 └── application.properties
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven
- MySQL Server
- IntelliJ IDEA (Recommended)

### Setup Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/RituPatel05/smartcart.git
   cd smartcart
   ```

2. **Create the database**
   ```sql
   CREATE DATABASE smartcart_db;
   ```

3. **Configure database credentials**

   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/smartcart_db
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Open in browser**
   ```
   http://localhost:8080
   ```

---
## 📸 Screenshots

### Home Page
![Home](screenshots/home-page.png)

### Login Page
![Login](screenshots/login-page.png)

### Explore Products
![Products](screenshots/explore-product.png)

### Shopping Cart
![Cart](screenshots/cart-page.png)

### My Orders
![Orders](screenshots/myorder-page.png)

### Profile
![Profile](screenshots/profile-page.png)

### Admin Dashboard
![Dashboard](screenshots/admin-dashboard.png)

### Categories
![Categories](screenshots/categories-page.png)

### SubCategories
![SubCategories](screenshots/subcategories-page.png)

### Product Management
![Products](screenshots/product-list.png)

### Manage Orders
![Orders](screenshots/manage-order.png)



---

## 🔮 Future Enhancements

- Online payment gateway integration
- Product reviews and ratings
- Wishlist functionality
- Email notifications for order updates

---

## 👤 Author

**Ritu Patel**
- Email: ritupatel0276@gmail.com
- GitHub: https://github.com/RituPatel05
- LinkedIn: [linkedin.com/in/ritu-patel-767b82243](https://linkedin.com/in/ritu-patel-767b82243)
