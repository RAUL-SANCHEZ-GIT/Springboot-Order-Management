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
  <img alt="Tests" src="https://img.shields.io/badge/Tests-Passing-brightgreen?logo=junit5&logoColor=white">
  <img alt="Status" src="https://img.shields.io/badge/Status-Active-brightgreen">
  <a href="LICENSE"><img alt="License" src="https://img.shields.io/badge/License-MIT-yellow.svg"></a>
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

-   ✅ **Full CRUD Functionality**: Complete and intuitive API for creating, reading, updating, and deleting orders.
-   ✅ **Advanced RESTful Features**: Includes **pagination**, **sorting**, and **filtering** capabilities via query parameters for scalable data retrieval.
-   ✅ **Robust Validation & Error Handling**: Implements `jakarta.validation` (`@Valid`) for all request DTOs and a centralized exception handler (`@ControllerAdvice`) for consistent, informative error responses.
-   ✅ **Multi-Environment Profiles**: Pre-configured for `dev`, `test`, and `prod` environments using Spring Profiles.
-   ✅ **Secure Configuration**: Uses environment variables for production secrets, ensuring no sensitive data is ever committed to source control.
-   ✅ **Production-Ready Monitoring**: Enabled **Spring Boot Actuator** endpoints (e.g., `/actuator/health`, `/actuator/info`) for application health checks and monitoring.
-   ✅ **Interactive API Documentation**: Integrated Swagger UI (OpenAPI) for live, interactive API exploration and testing.
-   ✅ **Robust Test Suite**: Full Unit (Mockito) and Integration (MockMvc) test coverage to ensure reliability and code quality.
-   ✅ **Layered Architecture**: A clean separation of concerns (`Controller` -> `Service` -> `Repository`) for high maintainability.

---

## 🛠️ Technology Stack & Tooling

| Category | Technology / Tool | Description |
| :--- | :--- | :--- |
| **Backend Framework** | [**Spring Boot 3**](https://spring.io/projects/spring-boot) | For building powerful, stand-alone web applications. |
| | [**Logback**](https://logback.qos.ch/) | Configured for environment-specific logging (console vs. file). |
| **Language** | [**Java 17**](https://www.oracle.com/java/technologies/javase/17-relnote-issues.html) | Leveraging modern language features for clean, efficient code. |
| **Configuration** | [**YAML**](https://yaml.org/) | For clean, structured, and profile-aware application configuration. |
| **Data Access** | [**Spring Data JPA**](https://spring.io/projects/spring-data-jpa) & **Hibernate** | For elegant and powerful database interactions. |
| | [**Jakarta Bean Validation**](https://beanvalidation.org/) | For server-side validation of request data (`@Valid`). |
| **Database** | [**MySQL**](https://www.mysql.com/) / [**H2**](https://www.h2database.com/html/main.html) | Configured for both production (MySQL) and dev/test (H2) environments. |
| **Testing & Docs** | [**Swagger (OpenAPI)**](https://swagger.io/) | For live, interactive API documentation (via `springdoc-openapi`). |
| | [**Spring Boot Actuator**](https://docs.spring.io/spring-boot/docs/current/reference/html/actuator.html) | For production-ready monitoring and health checks. |
| | [**JUnit 5**](https://junit.org/junit5/) & [**Mockito**](https://site.mockito.org/) | For comprehensive unit and integration testing. |
| | [**Postman**](https://www.postman.com/) | For manual API validation and testing. |

---

## 🚀 Getting Started

Follow these instructions to get the project up and running on your local machine.

### **Prerequisites**

-   **Java Development Kit (JDK) 17+**
-   **Apache Maven**
-   **MySQL Server** (running locally or accessible)

### **Installation & Execution**

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/RAUL-SANCHEZ-GIT/Springboot-Order-Management.git](https://github.com/RAUL-SANCHEZ-GIT/Springboot-Order-Management.git)
    cd Springboot-Order-Management
    ```

2.  **Set up your `dev` database:**
    -   In MySQL Workbench, create a schema (e.g., `order_db`) and a user, as detailed in the `application-dev.yml` file.

3.  **Build the project with Maven:**
    The Maven wrapper (`mvnw`) handles downloading the correct dependencies and building the project.
    ```bash
    ./mvnw clean package
    ```

4.  **Run the application:**
    By default, the application runs using the `dev` profile.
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

| Variable | Description | Example Value |
| :--- | :--- | :--- |
| `DB_URL` | The full JDBC URL for your production database. | `jdbc:mysql://your-db-host:3306/prod_db` |
| `DB_USERNAME` | The username for the production database. | `prod_user` |
| `DB_PASSWORD` | The password for the production database user. | `s3crEt_p@s5w0rd` |

#### Environment File Template

For convenience, you can use the following templates to create a script or `.env` file to manage your environment variables.

-   **On Linux/macOS:** (`.env.sh`)
    ```bash
    export DB_URL="jdbc:mysql://localhost:3306/orders"
    export DB_USERNAME="admin"
    export DB_PASSWORD="password123"
    ```
-   **On Windows (PowerShell):** (`.env.ps1`)
    ```powershell
    $env:DB_URL="jdbc:mysql://localhost:3306/orders"
    $env:DB_USERNAME="admin"
    $env:DB_PASSWORD="password123"
    ```

### Logging & Monitoring

-   **Logging**: Configured per-profile. `dev` and `test` log to the console, while `prod` logs to a rolling file (see `logback-spring.xml`).
-   **Actuator**: Key Actuator endpoints are enabled and exposed for the `prod` profile to monitor application health and diagnostics.
    -   `.../actuator/health`
    -   `.../actuator/info`

---

## 🔬 API Documentation & Testing

This project is configured with a full suite of documentation and testing tools.

### 1. Interactive API (Swagger UI)

Once the application is running, you can access the live, interactive Swagger documentation in your browser. This UI allows you to view all endpoints, see their request/response models, and execute test calls directly.

**URL**: `http://localhost:8081/swagger-ui.html`

### 2. Automated Testing (JUnit & Mockito)

This project includes a comprehensive suite of unit and integration tests. You can run all tests using the Maven wrapper. This command will execute all files ending in `Test.java` located in the `src/test/java` directory.

### 3. Manual Testing (Postman)

A Postman collection is included for manual end-to-end testing.

1.  **Start the application** (see steps above).
2.  **Import the Collection**: Open Postman and import the `Order-API.postman_collection.json` file.
3.  **Send Requests**: Start making calls to create, read, update, and delete orders! (Remember to use the `dev` port, e.g., `8081`).

### **Accessing the H2 Database Console (Test Profile Only)**

The H2 console is only enabled for the `test` profile. For the `dev` profile, you should use MySQL Workbench to view your data.
<details>
<summary><strong>Click to view Project Structure</strong></summary>

- `.mvn/`
- `docs/`
    - `images/`
        - `postman-201-created-response.png`
        - `Mysql-workbench-order-created.png`
- `src/`
    - `main/`
        - `java/com/meli/ordermanagement/`
            - `controller/`
                - `OrderController.java`
            - `exception/`
                - `GlobalExceptionHandler.java`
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
            - `logback-spring.xml`
    - `test/`
        - `java/com/meli/ordermanagement/`
            - `controller/`
                - `OrderControllerIntegrationTest.java`
            - `service/`
                - `OrderServiceTest.java`
- `.gitignore`
- `mvnw` & `mvnw.cmd`
- `pom.xml`
- `README.md`
- `start.sh`
- `Order-API.postman_collection.json`
- `prod.env.template`

</details>

---

## 🧠 Architectural Decisions

A few key decisions were made to ensure the project's success:

1.  **Layered ("N-Tier") Architecture**: Chosen for its excellent separation of concerns, making the application easier to debug, maintain, and scale.
2.  **Defensive Programming**: Implemented centralized exception handling (`@ControllerAdvice`) and request validation (`@Valid`) to ensure the API is robust against invalid data and behaves predictably.
3.  **Secure Production Configuration**: The use of environment variables (`${...}`) in the `prod` profile prevents sensitive credentials from ever being committed to the codebase, a fundamental security practice.
4.  **Testing Strategy**: Adopted a two-tiered testing approach. Unit tests (Mockito) ensure service logic is correct in isolation, while integration tests (MockMvc) validate the full API request-to-database flow, providing high confidence in the application's reliability.
5.  **H2 for Dev/Test Profiles**: Selected to allow any developer to run and test the application instantly without any external database setup, speeding up the development lifecycle.
6.  **Java 17 LTS**: Adopted to benefit from long-term support, performance improvements, and modern language features.

---

## 🚀 Future Enhancements & Roadmap

This project provides a solid foundation. The following improvements are planned to further enhance its modularity and production-readiness:

-   **Automated CI Pipeline**: Implement a GitHub Actions workflow to automatically build, test, and validate the application on every push, including automated tests for profile-specific configurations.
-   **Advanced Configuration**: Refactor configuration settings to use type-safe `@ConfigurationProperties` classes, improving modularity and making configuration easier to manage and test.
-   **Containerization**: Add a `Dockerfile` and `docker-compose.yml` to allow the application and its database to be run easily in any containerized environment.
-   **Enhanced Security**: Integrate Spring Security to protect endpoints, even if it's a simple API key or JWT-based authentication.

---

## 📸 Project Showcase & Testing Evidence

Here is visual evidence of the API working correctly, from the initial request in Postman to the final persisted data in the MySQL database.

### 1. Successful `POST` Request in Postman

A new order is sent to the `/api/orders` endpoint, resulting in a `201 Created` status and the newly created order object being returned.

### 2. Data Persisted in MySQL Database

The data from the API call is now permanently stored as a new row in the `orders` table, as verified in MySQL Workbench.

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the [issues page](https://github.com/RAUL-SANCHEZ-GIT/Springboot-Order-Management/issues).

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

<p align="center">
  <em>Developed with ❤️ for the Digital NAO team.</em>
</p>