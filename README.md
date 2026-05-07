# IT214_Lab_starter

## Overview

Welcome to the **IT214 Lab Starter** repository! This repository serves as a **template** for Java programming labs in the IT214 course. It provides a structured starting point for your assignments, ensuring consistency and ease of use throughout the course.

## Folder Structure

```
IT214_Lab_starter/
│── src/                # Source code files (Java classes)
│── lib/                # External libraries (if required)
│── test/               # Unit tests for your code
│── README.md           # Documentation for this repository
│── .gitignore          # Files to be ignored by Git
│── pom.xml / build.gradle  # Dependency management (if applicable)
```

## Getting Started

### 1. Clone the Repository

To use this template, **do not clone directly**. Instead, click **"Use this template"** on GitHub and create your own repository. Then, clone your new repository:

```sh
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name
```

### 2. Set Up Your Development Environment

Ensure you have the following installed:

- **Java Development Kit (JDK 17 or later)**
- **An IDE** (e.g., VS Code, IntelliJ IDEA, Eclipse, VS Code)
- **Maven/Gradle** (if using dependencies)

### 3. Running the Code

To compile and run your Java code:

```sh
cd src
javac Main.java
java Main
```

Or, if using **Maven**:

```sh
mvn compile
mvn exec:java -Dexec.mainClass="com.example.Main"
```

### 4. Writing and Running Tests

JUnit tests are located in the `test/` folder. Run them using:

```sh
mvn test
```
or directly in your IDE.

## Contributing

1. **Fork** this repository.
2. **Clone** your forked repo.
3. Create a **feature branch** (`git checkout -b feature-name`).
4. **Commit** your changes (`git commit -m "Description of changes"`).
5. **Push** the branch (`git push origin feature-name`).
6. Open a **Pull Request**.

## License

This project is intended for educational use. If you'd like to reuse it, please follow the institution's guidelines.

---

Feel free to modify this README to fit specific lab requirements! 🚀
