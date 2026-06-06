# Spring Demo

A simple Spring Framework demonstration project built using Maven. This project showcases the core concepts of Spring Dependency Injection (DI) and Inversion of Control (IoC) using XML-based and Java-based configuration.

## Features

* Spring Core Framework
* Dependency Injection (DI)
* Inversion of Control (IoC)
* XML Configuration
* Java-based Configuration
* Maven Project Structure
* Simple Bean Management Examples

## Technologies Used

* Java
* Spring Framework
* Maven
* IntelliJ IDEA

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── org/example/
│   │       ├── Alien.java
│   │       ├── Human.java
│   │       ├── Computer.java
│   │       ├── Desktop.java
│   │       ├── Laptop.java
│   │       ├── App.java
│   │       └── config/
│   │           └── ApplicationConf.java
│   └── resources/
│       └── Spring.xml
└── test/
    └── java/
        └── org/example/
            └── AppTest.java
```

## Getting Started

### Prerequisites

* JDK 8 or above
* Maven
* IntelliJ IDEA (Optional)

### Clone the Repository

```bash
git clone https://github.com/ISHWAR-GOND/Spring-Demo.git
cd Spring-Demo
```

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn exec:java
```

Or run the `App.java` file directly from your IDE.

## Learning Objectives

This project was created to understand:

* Spring Bean Creation
* Dependency Injection
* Constructor Injection
* Setter Injection
* XML-based Configuration
* Java-based Configuration
* Bean Lifecycle Basics

## Author

**Ishwar Gond**

B.Sc. Computer Science Student
Aspiring Java Developer

## License

This project is created for learning and educational purposes.
