# Customer Management System (CMS)

## 📌 Project Overview
The Customer Management System (CMS) is a dynamic web application developed using Spring Boot. The system allows customers to browse products easily and retrieve product information such as price and release date through an AI-powered chatbot.

---

## 🛠 Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- H2 Database (Testing)
- Thymeleaf
- Maven
- VS Code

---

## 📂 Project Structure
src
├── main
│ ├── java/com/cms
│ │ ├── config
│ │ ├── controller
│ │ ├── model
│ │ ├── repository
│ │ └── service
│ └── resources
│ ├── static
│ ├── templates
│ └── application.properties
└── test
├── java/com/cms
└── resources/application-test.properties
---

## ▶️ How to Run the Project
1. Create a MySQL database named `cms_db`
2. Update database credentials in `application.properties`
3. Open the project in VS Code
4. Run:
mvn spring-boot:run

5. Access the system at:
http://localhost:8080

---


---

## 🧪 Running Tests
mvn test
---


---

## 🤖 AI Chatbot
The chatbot assists users in finding products by name, price range, and release date. It improves user experience by reducing search effort.

---

## 📘 Author
Customer Management System – Software Engineering Project
