# Cloud Resource Management System (CRMS)

A comprehensive cloud resource management system built with Spring Boot for managing cloud resources, users, billing, and usage tracking across multiple regions.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [Project Structure](#project-structure)
- [API Endpoints](#api-endpoints)
- [Database Schema](#database-schema)
- [Contributing](#contributing)

## 🎯 Overview

The Cloud Resource Management System (CRMS) is an enterprise-level application designed to manage cloud resources efficiently. It provides role-based access control for administrators, regional managers, resource managers, and end-users to allocate, monitor, and bill cloud resources.

**Course**: Enterprise Software Design  
**Version**: 0.0.1-SNAPSHOT

## ✨ Features

- **Multi-Role User Management**: Support for Admin, Regional Manager, Resource Manager, and Client roles
- **Resource Allocation**: Dynamic allocation and management of cloud resources
- **Regional Management**: Multi-region support with state-region mapping
- **Pricing Management**: Flexible pricing models for different resource types
- **Usage Tracking**: Detailed logging and monitoring of resource usage
- **Billing System**: Automated billing based on resource consumption
- **Payment Processing**: Integrated payment tracking and management
- **Reporting**: Generate detailed reports on resource usage and billing
- **Responsive UI**: Thymeleaf-based templates for user-friendly interfaces

## 🛠 Technology Stack

- **Backend Framework**: Spring Boot 3.4.1
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: MySQL 8.0.33
- **ORM**: Hibernate
- **View Template**: Thymeleaf & JSP
- **Application Server**: Apache Tomcat (Embedded)
- **PDF Generation**: iText PDF 5.5.13.4
- **Validation**: Jakarta Validation API 3.0.2

## 📦 Prerequisites

Before running this application, ensure you have:

- **Java Development Kit (JDK)**: Version 17 or higher
- **Maven**: Version 3.6 or higher
- **MySQL**: Version 8.0 or higher
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code (recommended)

## 🚀 Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/mhitjain/Cloud-Resource-Mangement-System.git
   cd Cloud-Resource-Mangement-System
   ```

2. **Set up MySQL Database**
   ```sql
   CREATE DATABASE crms;
   ```

3. **Configure Database Credentials**
   
   Update the database configuration in `src/main/java/com/project/crms/CrmsApplication.java`:
   ```java
   settings.put("hibernate.connection.url", "jdbc:mysql://localhost:3306/crms");
   settings.put("hibernate.connection.username", "your_username");
   settings.put("hibernate.connection.password", "your_password");
   ```

4. **Build the project**
   ```bash
   ./mvnw clean install
   ```

## ⚙️ Configuration

### Application Properties

Located at `src/main/resources/application.properties`:

```properties
spring.application.name=crms
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
```

### Database Configuration

The application uses Hibernate with the following settings:
- **Dialect**: MySQL
- **DDL Auto**: Update (automatically creates/updates tables)
- **Show SQL**: Enabled for development

## 🏃 Running the Application

### Using Maven Wrapper (Recommended)

```bash
./mvnw spring-boot:run
```

### Using Maven

```bash
mvn spring-boot:run
```

### Using JAR

```bash
./mvnw clean package
java -jar target/crms-0.0.1-SNAPSHOT.war
```

The application will start on `http://localhost:8080`

## 📁 Project Structure

```
Cloud-Resource-Mangement-System/
├── src/
│   ├── main/
│   │   ├── java/com/project/crms/
│   │   │   ├── CrmsApplication.java          # Main Spring Boot application
│   │   │   ├── ServletInitializer.java       # WAR deployment initializer
│   │   │   ├── config/                       # Configuration classes
│   │   │   ├── controller/                   # REST and Web controllers
│   │   │   │   ├── AdminController.java
│   │   │   │   ├── LoginController.java
│   │   │   │   ├── PaymentController.java
│   │   │   │   ├── ResourceController.java
│   │   │   │   └── ...
│   │   │   ├── dao/                          # Data Access Objects
│   │   │   │   ├── BillDAO.java
│   │   │   │   ├── ClientDAO.java
│   │   │   │   ├── ResourceDAO.java
│   │   │   │   └── ...
│   │   │   ├── model/                        # Entity models
│   │   │   │   ├── User.java
│   │   │   │   ├── Client.java
│   │   │   │   ├── Resource.java
│   │   │   │   └── ...
│   │   │   ├── services/                     # Business logic services
│   │   │   └── utilities/                    # Helper utilities
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/                       # CSS, JS, images
│   │       └── templates/                    # Thymeleaf templates
│   │           ├── index.html
│   │           ├── dashboard.html
│   │           ├── admin-console.html
│   │           └── ...
│   └── test/                                 # Test cases
├── pom.xml                                   # Maven configuration
└── README.md
```

## 🔌 API Endpoints

### User Management
- **Admin Console**: `/admin`
- **User Console**: `/console`
- **Login**: `/login-admin`, `/login-user`, `/login-regional-manager`, `/login-resource-manager`
- **Signup**: `/signup`, `/signup-client`

### Resource Management
- **Resources**: `/resources`
- **Resource Types**: `/resource-types`
- **Resource Manager Console**: `/resource-manager-console`

### Billing & Payments
- **Payment**: `/payment`
- **Pricing Details**: `/pricing-details`
- **Usage Logs**: `/usage-logs`

### Reports
- **Dashboard**: `/dashboard`
- **Reports**: `/reports`

## 🗄 Database Schema

The application manages the following main entities:

- **User**: System users with role-based access
- **Client**: Customer information
- **Role**: User roles (Admin, Regional Manager, Resource Manager, User)
- **Region**: Geographic regions for resource distribution
- **StateRegionMapping**: Mapping between states and regions
- **Resource**: Cloud resources (VMs, storage, etc.)
- **ResourceType**: Types of available resources
- **ResourceAllocation**: Resource assignment to clients
- **PricingDetail**: Pricing information for resources
- **UsageLog**: Tracking resource usage
- **Bill**: Generated bills for clients
- **Payment**: Payment transactions

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is part of an academic assignment for Enterprise Software Design.

## 👥 Authors

- **Mohit Jain** - [mhitjain](https://github.com/mhitjain)

## 📧 Contact

For any queries, please reach out at: jain.mohi@northeastern.edu

---

**Note**: Remember to update database credentials before running the application. Never commit sensitive information like passwords to version control.
