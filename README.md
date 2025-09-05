# Orion - Spring Boot Edition

Orion is an intelligent tool that lets you interact with your database in **natural language** using the power of AI. This version is a complete rewrite of the original Python project in Java, using the Spring Boot framework.

## 🚀 Features

- **Natural Language Queries**: Type a question in plain English, and the assistant will generate the appropriate SQL, execute it, and show you the results.
- **Modern Java Stack**: Built with Java 21, Spring Boot 3, and Gradle for a robust and modern backend.
- **Dynamic Database Schema**: The application automatically inspects the database schema to provide relevant context to the AI.
- **Managed Database Schema**: Uses Liquibase for managing database changes, ensuring your schema is always consistent.

## 🛠️ Technology Stack

- **Backend**: Java 21, Spring Boot 3
- **Build Tool**: Gradle (with Kotlin DSL)
- **Database**: H2 (In-Memory), Liquibase (Migrations)
- **Frontend**: Thymeleaf, Bootstrap 5
- **AI**: OpenAI GPT-3.5/4

## 📦 Installation & Setup

### Prerequisites

- Java JDK 21 or later
- Gradle 8.5 or later (optional, the wrapper is included)
- An OpenAI API Key

### Running the Application

2.  **Set your OpenAI API key**
    Open the file `src/main/resources/application.yaml` and replace `YOUR_OPENAI_API_KEY_HERE` with your actual key.

3.  **Make the Gradle wrapper executable** (if not already)
    ```bash
    chmod +x gradlew
    ```

4.  **Run the application**
    ```bash
    ./gradlew bootRun
    ```
    The application will start, and the H2 database will be initialized with sample data via Liquibase.

5.  **Access the application**
    Open your browser and navigate to:
    [http://localhost:8080](http://localhost:8080)

## 📄 License

This project is distributed under the original open-source license.