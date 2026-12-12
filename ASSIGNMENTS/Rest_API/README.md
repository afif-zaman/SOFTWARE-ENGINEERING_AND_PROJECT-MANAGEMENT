
# Student Management REST API Using Spring Boot

## Student Information

| Field | Details |
|---|---|
| Student Name | Afif Zaman |
| Student ID | IT23059 |
| Course | Software Engineering and Project Management |
| Project Title | Student Management REST API Using Spring Boot |

---

## 1. Project Overview

This project is a RESTful Student Management API developed using Java and Spring Boot.

The application allows users to perform basic student management operations, including adding, viewing, updating, and deleting student records.

Student information is stored temporarily in an in-memory Java `ArrayList`. No external database is required.

## 2. Technologies Used

- Java
- Spring Boot
- Spring Web
- Maven
- Postman
- IntelliJ IDEA

## 3. Student Information Structure

Each student record contains the following fields:

| Field | Description |
|---|---|
| id | Unique student ID |
| name | Student name |
| email | Student email address |
| department | Student department |
| semester | Current semester |

## 4. REST API Endpoints

Base URL: `http://localhost:8080`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a new student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve a student by ID |
| PUT | `/api/students/{id}` | Update student information |
| DELETE | `/api/students/{id}` | Delete a student |

## 5. Sample JSON Request

The following JSON structure can be used to add a new student through Postman.

```json
{
  "id": 103,
  "name": "Afif Zaman",
  "email": "afif@example.com",
  "department": "CSE",
  "semester": "5th"
}
```

## 6. How to Run the Project

1. Download or clone this repository.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to download the required dependencies.
4. Run `StudentManagementApplication.java`.
5. The application will start at:

   `http://localhost:8080`

## 7. Testing with Postman

The API can be tested using Postman.

Send requests to the endpoints listed above and verify the returned HTTP status codes and response data.

### Expected HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request completed successfully |
| 201 Created | Student successfully added |
| 404 Not Found | Requested student does not exist |
| 409 Conflict | Duplicate student ID |

## 8. Project Structure

```text
student-management-rest-api/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── assignment/
│       │           ├── StudentManagementApplication.java
│       │           ├── controller/
│       │           │   └── StudentController.java
│       │           ├── model/
│       │           │   └── Student.java
│       │           └── service/
│       │               └── StudentService.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
└── README.md
```

## 9. Data Storage

This project uses Java's `ArrayList` to store student records in memory.

The records remain available while the application is running. Since no database is connected, the records are reset when the application restarts.

## 10. Conclusion

This project demonstrates the development of a basic REST API using Spring Boot. It covers CRUD operations, HTTP methods, JSON data exchange, and API testing using Postman.
