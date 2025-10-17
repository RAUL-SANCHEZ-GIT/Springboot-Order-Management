<p align="center">
  <div style="background-color: #0d1117; padding: 20px; text-align: center; border-radius: 8px;">
    <h1 style="color: #58a6ff; font-size: 3em; margin: 0;">📦 Order Management System API</h1>
    <p style="color: #c9d1d9; font-size: 1.2em;">A modern, reliable, and scalable backend solution built with Java & Spring Boot.</p>
  </div>
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-17-blue?logo=openjdk&logoColor=white">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring_Boot-3.x.x-green?logo=spring&logoColor=white">
  <img alt="Maven" src="https://img.shields.io/badge/Build-Maven-red?logo=apache-maven&logoColor=white">
  <img alt="Status" src="https://img.shields.io/badge/Status-Active-brightgreen">
  <a href="LICENSE"><img alt="License" src="https://img.shields.io/badge/License-MIT-yellow.svg"></a>
  <img alt="PRs Welcome" src="https://img.shields.io/badge/PRs-welcome-blue.svg">
</p>

---

### **Welcome to the Order Management System API!** This project is not just a collection of endpoints; it's a complete, from-scratch solution designed to solve a critical business problem: a failing e-commerce order system.

## 🎯 The Challenge & The Solution

<details>
  <summary><strong>The Problem Statement</strong></summary>
  
  An e-commerce platform was experiencing significant operational issues due to a misconfigured, unstable order management system. This resulted in data loss, constant customer complaints, and a direct impact on revenue. A complete, reliable, and maintainable replacement was urgently needed.
</details>

<details open>
  <summary><strong>The Solution Delivered</strong></summary>
  
  This API was engineered as the definitive solution. Built on the modern and robust Spring Boot 3 framework, it provides a stable, predictable, and well-documented system for all order-related operations. It follows industry best practices to ensure that the system is not only functional today but also scalable for the future.
</details>

---

## ✨ Core Features

- ✅ **Full CRUD Functionality**: Complete and intuitive API for creating, reading, updating, and deleting orders.
- ✅ **Layered Architecture**: A clean separation of concerns (`Controller` -> `Service` -> `Repository`) for high maintainability.
- ✅ **In-Memory Database**: Pre-configured with H2 for a zero-setup, "run-anywhere" development experience.
- ✅ **Comprehensive Documentation**: Every endpoint is documented with JavaDoc and included in a ready-to-use Postman collection.
- ✅ **Best Practices**: Utilizes modern Java 17 features and adheres to standard RESTful API design principles.

---

## 🛠️ Technology Stack & Tooling

| Category                 | Technology / Tool                                                                                                                              |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| **Backend Framework** | [**Spring Boot 3**](https://spring.io/projects/spring-boot) - For building powerful, stand-alone web applications.                               |
| **Language** | [**Java 17**](https://www.oracle.com/java/technologies/javase/17-relnote-issues.html) - Leveraging modern language features for clean, efficient code. |
| **Data Access** | [**Spring Data JPA**](https://spring.io/projects/spring-data-jpa) & **Hibernate** - For elegant and powerful database interactions.                 |
| **Database** | [**H2 In-Memory Database**](https://www.h2database.com/html/main.html) - For seamless development and testing.                                   |
| **Build & Dependencies** | [**Apache Maven**](https://maven.apache.org/) - For reliable project building and dependency management.                                         |
| **API Testing** | [**Postman**](https://www.postman.com/) - For manual testing and API exploration.                                                                |

---

## 🚀 Getting Started

Get the API server up and running on your local machine in just a few steps.

### **Prerequisites**
- **Java Development Kit (JDK) 17+**
- **Apache Maven**

### **Installation & Execution**

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/RAUL-SANCHEZ-GIT/Springboot-Order-Management.git
    cd springboot-order-management
    ```

2.  **Build the project with Maven:**
    The Maven wrapper (`mvnw`) handles downloading the correct dependencies and building the project.
    ```bash
    ./mvnw clean package
    ```

3.  **Run the application:**
    Once built, the executable `.jar` will be in the `/target` directory.
    ```bash
    java -jar target/order-api-0.0.1-SNAPSHOT.jar
    ```
    The API will be live at `http://localhost:8080`.

---

## 🔬 API Usage & Testing

The fastest way to interact with the API is through the provided Postman collection.

1.  **Start the application** (see steps above).
2.  **Import the Collection**: Open Postman and import the `Order-API.postman_collection.json` file.
3.  **Send Requests**: Start making calls to create, read, update, and delete orders!

### **Accessing the H2 Database Console**

For a direct look at the data, the H2 console is enabled during development.
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:orderdb`
- **Username**: `sa`
- **Password**: `password`

<details>
<summary><strong>Click to view Project Structure</strong></summary>

```
.
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/com/meli/ordermanagement/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── OrderApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── mvnw & mvnw.cmd
├── pom.xml
├── README.md
├── start.sh
└── Order-API.postman_collection.json
```
</details>

---

## 🧠 Architectural Decisions

A few key decisions were made to ensure the project's success:

1.  **Layered ("N-Tier") Architecture**: Chosen for its excellent separation of concerns, making the application easier to debug, maintain, and scale.
2.  **H2 for Development Profile**: Selected to allow any developer to run and test the application instantly without any external database setup, speeding up the development lifecycle.
3.  **Java 17 LTS**: Adopted to benefit from long-term support, performance improvements, and modern language features like Records and Pattern Matching for `instanceof`.

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the [issues page](https://github.com/your-username/springboot-order-management/issues).

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

<p align="center">
  <em>Developed with ❤️ for the Digital NAO team.</em>
</p>