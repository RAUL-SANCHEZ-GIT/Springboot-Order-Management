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
- ✅ **Multi-Environment Profiles**: Pre-configured for `dev`, `test`, and `prod` environments using Spring Profiles for seamless deployment.
- ✅ **Secure Configuration**: Uses environment variables for production secrets, ensuring no sensitive data is ever committed to source control.
- ✅ **Layered Architecture**: A clean separation of concerns (`Controller` -> `Service` -> `Repository`) for high maintainability.
- ✅ **Comprehensive Documentation**: Every endpoint is documented with JavaDoc and included in a ready-to-use Postman collection.

---

## 🛠️ Technology Stack & Tooling

| Category                 | Technology / Tool                                                                                                                              |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| **Backend Framework** | [**Spring Boot 3**](https://spring.io/projects/spring-boot) - For building powerful, stand-alone web applications.                               |
| **Language** | [**Java 17**](https://www.oracle.com/java/technologies/javase/17-relnote-issues.html) - Leveraging modern language features for clean, efficient code. |
| **Configuration** | [**YAML**](https://yaml.org/) - For clean, structured, and profile-aware application configuration.                                                  |
| **Data Access** | [**Spring Data JPA**](https://spring.io/projects/spring-data-jpa) & **Hibernate** - For elegant and powerful database interactions.                 |
| **Database** | [**H2 In-Memory Database**](https://www.h2database.com/html/main.html) - For seamless development and testing.                                   |
| **Build & Dependencies** | [**Apache Maven**](https://maven.apache.org/) - For reliable project building and dependency management.                                         |
| **API Testing** | [**Postman**](https://www.postman.com/) - For manual testing and API exploration.                                                                |

---

## 🚀 Getting Started

Follow these instructions to get the project up and running on your local machine.

### **Prerequisites**
- **Java Development Kit (JDK) 17+**
- **Apache Maven**

### **Installation & Execution**

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/RAUL-SANCHEZ-GIT/Springboot-Order-Management.git](https://github.com/RAUL-SANCHEZ-GIT/Springboot-Order-Management.git)
    cd springboot-order-management
    ```

2.  **Build the project with Maven:**
    The Maven wrapper (`mvnw`) handles downloading the correct dependencies and building the project.
    ```bash
    ./mvnw clean package
    ```

3.  **Run the application:**
    By default, the application runs using the `dev` profile. See the **Environment Configuration** section below for how to activate other profiles.
    ```bash
    java -jar target/order-api-0.0.1-SNAPSHOT.jar
    ```
    The API will be live at `http://localhost:8081` (the port for the `dev` profile).

---

## ⚙️ Environment Configuration

This project uses Spring Profiles to manage environment-specific configurations. The following profiles are available: `dev`, `test`, and `prod`.

### Activating a Profile

You can activate a specific profile by passing a Java system property (`-Dspring.profiles.active`) when running the application.

-   **Development (default):**
    ```bash
    # No profile needed, 'dev' is active by default
    java -jar target/order-api-0.0.1-SNAPSHOT.jar
    ```
-   **Production:**
    ```bash
    # Make sure to set environment variables first!
    java -jar -Dspring.profiles.active=prod target/order-api-0.0.1-SNAPSHOT.jar
    ```

### Production Environment Variables

To run the application with the `prod` profile, you **must** set the following environment variables on your server. This is a critical security measure.

| Variable        | Description                                       | Example Value                                              |
| :-------------- | :------------------------------------------------ | :--------------------------------------------------------- |
| `DB_URL`        | The full JDBC URL for your production database.   | `jdbc:postgresql://your-db-host:5432/your_db_name`         |
| `DB_USERNAME`   | The username for the production database.         | `prod_user`                                                |
| `DB_PASSWORD`   | The password for the production database user.    | `s3crEt_p@s5w0rd`                                          |

#### How to Set Environment Variables

-   **On Linux/macOS:**
    ```bash
    export DB_URL="jdbc:postgresql://localhost:5432/orders"
    export DB_USERNAME="admin"
    export DB_PASSWORD="password123"
    ```
-   **On Windows (PowerShell):**
    ```powershell
    $env:DB_URL="jdbc:postgresql://localhost:5432/orders"
    $env:DB_USERNAME="admin"
    $env:DB_PASSWORD="password123"
    ```

---

## 🔬 API Usage & Testing

The fastest way to interact with the API is through the provided Postman collection.

1.  **Start the application** (see steps above).
2.  **Import the Collection**: Open Postman and import the `Order-API.postman_collection.json` file.
3.  **Send Requests**: Start making calls to create, read, update, and delete orders!

### **Accessing the H2 Database Console (Dev Profile Only)**

For a direct look at the data, the H2 console is enabled during development.
- **URL**: `http://localhost:8081/h2-console`
- **JDBC URL**: `jdbc:h2:mem:orderdb`
- **Username**: `sa`
- **Password**: `password`
<details>
<summary><strong>Click to view Project Structure</strong></summary>

- `.mvn/`
- `src/`
    - `main/`
        - `java/com/meli/ordermanagement/`
            - `controller/`
                - `OrderController.java`
            - `model/`
                - `Order.java`
            - `repository/`
                - `OrderRepository.java`
            - `service/`
                - `OrderService.java`
            - `OrderApiApplication.java`
        - `resources/`
            - `application.yml`
            - `application-dev.yml`
            - `application-prod.yml`
            - `application-test.yml`
    - `test/`
- `.gitignore`
- `mvnw` & `mvnw.cmd`
- `pom.xml`
- `README.md`
- `start.sh`
- `Order-API.postman_collection.json`

</details>

---

## 🧠 Architectural Decisions

A few key decisions were made to ensure the project's success:

1.  **Layered ("N-Tier") Architecture**: Chosen for its excellent separation of concerns, making the application easier to debug, maintain, and scale.
2.  **H2 for Development Profile**: Selected to allow any developer to run and test the application instantly without any external database setup, speeding up the development lifecycle.
3.  **Secure Production Configuration**: The use of environment variables (`${...}`) in the `prod` profile prevents sensitive credentials from ever being committed to the codebase, a fundamental security practice.
4.  **Java 17 LTS**: Adopted to benefit from long-term support, performance improvements, and modern language features.

---
---

## 📸 Project Showcase & Testing Evidence

Here is visual evidence of the API working correctly, from the initial request in Postman to the final persisted data in the MySQL database.

### 1. Successful `POST` Request in Postman

A new order is sent to the `/api/orders` endpoint, resulting in a `201 Created` status and the newly created order object being returned.

![Postman Success Response](docs/images/postman-201-created-response.png)

### 2. Data Persisted in MySQL Database

The data from the API call is now permanently stored as a new row in the `orders` table, as verified in MySQL Workbench.

![MySQL Workbench Data](docs/images/mysql-workbench-order-created.png)
## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the [issues page](https://github.com/RAUL-SANCHEZ-GIT/Springboot-Order-Management/issues).

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

<p align="center">
  <em>Developed with ❤️ for the Digital NAO team.</em>
</p>