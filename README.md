# Quiz Application Desktop 🎓

A scalable and flexible desktop application for creating, managing, and taking quizzes. Built with **Java, JavaFX, JDBC, and MySQL**, this application demonstrates a strong application of Object-Oriented Programming (OOP) principles and various Software Design Patterns.

## 🚀 Features & Architecture

This project was built with a focus on maintainability and performance, heavily utilizing Design Patterns to solve complex software engineering problems:

*   **Dynamic Question Filtering (Decorator Pattern):** 
    Architected a highly extensible filtering engine. Users can filter questions by multiple combinations (Category, Keyword, Difficulty Level) on the fly, without modifying the core query logic.
*   **Flexible Exam Generation (Strategy Pattern):** 
    Implemented multiple algorithms for generating exams (e.g., fixed-length exams, specific criteria-based exams). The Strategy Pattern allows the system to easily switch between these algorithms at runtime.
*   **Memory Optimization (Flyweight Pattern):** 
    Designed to handle large question banks efficiently. The Flyweight Pattern is used to cache and reuse shared question objects, significantly reducing memory overhead when loading data from the MySQL database.
*   **Dynamic UI Theming (Factory Pattern):** 
    The application supports multiple UI themes (Dark, Light, Default). The Factory Pattern is utilized to manage the creation of these themes, allowing users to switch themes seamlessly without restarting the app.

## 🛠️ Technology Stack

*   **Language:** Java (JDK 11+)
*   **GUI Framework:** JavaFX
*   **Database:** MySQL
*   **Database Connectivity:** JDBC
*   **Build Tool:** Maven

## 📋 Prerequisites

Before you begin, ensure you have met the following requirements:
*   Java Development Kit (JDK) 11 or higher installed.
*   MySQL Server installed and running.
*   Maven installed.

## ⚙️ Setup & Installation

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/canhhuynh2208/QuizAppDesktop.git](https://github.com/canhhuynh2208/QuizAppDesktop.git)
    cd QuizAppDesktop
    ```

2.  **Database Configuration:**
    *   Create a new MySQL database for the project (e.g., `quiz_db`).
    *   Import the provided SQL schema (if applicable) located in the project directory.
    *   Update the database connection settings (URL, Username, Password) in the `src/main/java/com/htc/utils/MyConnector.java` or `MyConfigs.java` file.

3.  **Build the project using Maven:**
    ```bash
    mvn clean install
    ```

4.  **Run the application:**
    ```bash
    mvn javafx:run
    ```

## 👨‍💻 Author

**Huynh The Canh**
*   GitHub: [@canhhuynh2208](https://github.com/canhhuynh2208)
*   Email: huynhthecanhpvh@gmail.com
