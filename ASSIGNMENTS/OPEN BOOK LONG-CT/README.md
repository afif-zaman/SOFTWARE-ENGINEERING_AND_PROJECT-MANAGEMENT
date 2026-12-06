# Assignment: Spring Boot Cognitive Skills Assessment

## Student Information

| Information | Details |
|---|---|
| Student Name | Afif Zaman |
| Student ID | IT23059 |
| Course | Software Engineering and Project Management |
| Department | Information and Communication Technology |
| University | Mawlana Bhashani Science and Technology University |

## Introduction

This assignment focuses on identifying and correcting common errors in Spring Boot applications. It covers Spring Boot configuration, Spring Data JPA, annotations, Dependency Injection, Inversion of Control (IoC), JDBC, and REST APIs.

Each question contains code with one or more errors. The objective is to identify the errors, explain why they occur, and provide corrected implementations.

---

## Question 1: Spring Boot Application Configuration

### Identified Errors

1. The `@SpringBootApplication` annotation is missing.
2. The required `SpringApplication` import is missing.
3. The `SpringApplication.run()` method should receive the application arguments.

### Corrected Code

```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

### Explanation

The `@SpringBootApplication` annotation identifies the main class of a Spring Boot application. It combines configuration, component scanning, and auto-configuration features.

The `SpringApplication.run()` method starts the application and initializes the Spring Application Context. Passing `args` allows command-line arguments to be supplied to the application.

---

## Question 2: Incorrect Annotation and Bean Registration

### Identified Errors

1. `@Repository` is incorrectly used on the `OrderService` class.
2. The repository class is not registered as a Spring Bean.
3. The service depends on a repository that Spring cannot automatically detect.

### Corrected Code

**OrderService.java**

```java
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }
}
```

**OrderRepository.java**

```java
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
}
```

### Explanation

The `@Service` annotation identifies a class that contains business logic.

The `@Repository` annotation identifies a class responsible for data access. It also supports Spring's persistence exception translation.

Spring automatically detects these annotated classes through component scanning and registers them as Beans.

Constructor injection allows Spring to provide the required repository object when creating the service.

---

## Question 3: Incorrect Dependency Injection Order

### Identified Errors

1. The `repo` field is initialized through field injection.
2. Field injection occurs after the object has been constructed.
3. The `status` variable tries to access `repo` before dependency injection takes place.
4. This can cause a `NullPointerException`.

### Corrected Code

```java
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    private final PaymentRepository repo;
    private final String status;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
        this.status = repo.getStatus();
    }
}
```

### Explanation

The problem occurs because Java initializes instance fields during object construction, before Spring performs field injection.

Constructor injection solves this problem because Spring provides the required dependency when creating the object.

It also makes the dependency explicit and allows the field to be declared `final`.

---

## Question 4: Multiple Implementations and Bean Ambiguity

### Identified Errors

1. There are two Spring Beans implementing the `Notifier` interface.
2. Spring cannot determine which implementation should be injected.
3. This causes a `NoUniqueBeanDefinitionException`, generally reported through a dependency injection failure such as `UnsatisfiedDependencyException`.

### Solution 1: Using `@Primary`

```java
@Component
@Primary
public class EmailNotifier implements Notifier {

    public void send() {
        System.out.println("Email sent");
    }
}
```

### Solution 2: Using `@Qualifier`

```java
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final Notifier notifier;

    public NotificationService(
            @Qualifier("smsNotifier") Notifier notifier) {
        this.notifier = notifier;
    }
}
```

### Explanation

When multiple Beans implement the same interface, Spring needs a way to identify which Bean should be injected.

The `@Primary` annotation marks one implementation as the default choice.

The `@Qualifier` annotation explicitly identifies the required Bean by its name or qualifier.

Both approaches resolve ambiguity in dependency injection.

---

## Question 5: Manual Object Creation Instead of IoC

### Identified Errors

1. The `AppConfig` object is manually created using the `new` keyword.
2. The `DataSource` is manually obtained instead of being injected by Spring.
3. This bypasses Spring's normal Inversion of Control process.
4. Manually creating the configuration class can bypass Spring's configuration management and Bean lifecycle.

### Corrected Code

```java
import javax.sql.DataSource;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final DataSource dataSource;

    public UserService(DataSource dataSource) {
        this.dataSource = dataSource;
    }
}
```

### Explanation

Inversion of Control (IoC) means that object creation and dependency management are handled by the Spring Framework rather than manually by the programmer.

The `@Configuration` annotation identifies a configuration class, while `@Bean` tells Spring to manage the returned object as a Bean.

Instead of manually creating the configuration object, the application should allow Spring to manage the `DataSource` and inject it wherever required.

---

## Question 6: JPA Entity Errors

### Identified Errors

1. The primary key field is missing the `@Id` annotation.
2. The `email` declaration is missing a semicolon.
3. The entity does not explicitly provide a no-argument constructor.
4. The ID generation strategy is not specified if automatically generated IDs are required.

### Corrected Code

```java
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    public Student() {
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
```

### Explanation

The `@Entity` annotation marks the class as a JPA entity that can be mapped to a database table.

The `@Id` annotation identifies the primary key of the entity.

The `@GeneratedValue` annotation specifies how the primary key should be generated.

The `@Column` annotation allows additional configuration of a database column.

JPA entities must have a public or protected no-argument constructor. Getters and setters are commonly provided to access and modify entity properties.

---

## Question 7: Incorrect Spring Data JPA Repository

### Identified Errors

1. A Spring Data JPA repository should generally be declared as an interface.
2. The repository does not extend `JpaRepository`.
3. The `findByNameAndAge()` method has no parameters.
4. The `Student` entity must contain the corresponding `name` and `age` properties for this derived query method.

### Corrected Code

**StudentRepository.java**

```java
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    List<Student> findByNameAndAge(String name, int age);
}
```

**Student.java**

The entity should contain the corresponding properties:

```java
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int age;

    public Student() {
    }
}
```

### Explanation

`JpaRepository` provides ready-made database operations such as saving, deleting, updating, and retrieving records.

The first generic parameter represents the entity type, while the second represents its primary key type.

Spring Data JPA uses method names to generate queries automatically.

For example, `findByNameAndAge(String name, int age)` retrieves students whose name and age match the supplied values.

---

## Question 8: SQL Injection and Resource Management

### Identified Errors

1. User input is directly concatenated into an SQL query.
2. This makes the application vulnerable to SQL injection.
3. The `Connection`, `Statement`, and `ResultSet` are not explicitly closed.
4. Not closing database resources can cause resource leaks.

### Corrected Code

```java
public void getUser(String name) throws SQLException {

    String sql = "SELECT * FROM users WHERE name = ?";

    try (
        Connection con = DriverManager.getConnection(url, user, pass);
        PreparedStatement stmt = con.prepareStatement(sql)
    ) {

        stmt.setString(1, name);

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getString("name"));
            }
        }
    }
}
```

### Explanation

SQL injection occurs when untrusted user input is directly inserted into an SQL statement.

`PreparedStatement` uses parameter placeholders to separate SQL instructions from user-provided values. This helps prevent SQL injection.

The try-with-resources statement automatically closes resources when execution finishes, even if an exception occurs.

This makes JDBC code safer and more reliable.

---

## Question 9: REST Controller Annotation Errors

### Identified Errors

1. `@Controller` is used instead of `@RestController` for a REST API that returns objects directly as response bodies.
2. The `@PathVariable` annotation is missing from the `id` parameter.
3. The `@RequestBody` annotation is missing from the POST method parameter.
4. The required imports are missing.

### Corrected Code

```java
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.findById(id);
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return studentService.save(student);
    }
}
```

### Explanation

The `@RestController` annotation combines `@Controller` and `@ResponseBody`. It allows returned Java objects to be converted into HTTP response bodies, commonly JSON.

The `@PathVariable` annotation extracts a value from the URL.

The `@RequestBody` annotation converts the incoming HTTP request body into a Java object.

These annotations allow the controller to handle REST API requests correctly.

---

## Question 10: Optional Handling and REST Delete Operation

### Identified Errors

1. `Optional.get()` is called without checking whether a student exists.
2. If the student is not found, `Optional.get()` throws a `NoSuchElementException`.
3. A delete operation should use `@DeleteMapping` rather than `@GetMapping`.
4. The delete endpoint should follow a suitable REST resource URI.
5. The methods do not explicitly communicate appropriate HTTP response statuses.

### Corrected Code

```java
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {

        Optional<Student> student =
                studentRepository.findById(id);

        return student
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
```

### Explanation

The `findById()` method returns an `Optional<Student>`, which represents a value that may or may not exist.

Using `Optional.map()` and `orElseGet()` allows the application to handle missing records safely without directly calling `get()`.

The `@DeleteMapping` annotation is designed to handle HTTP DELETE requests.

`ResponseEntity` allows the controller to return an HTTP response with an appropriate status code.

In this example:

- `200 OK`: The student was found and returned.
- `404 Not Found`: The requested student does not exist.
- `204 No Content`: The student was successfully deleted.

---

## Conclusion

Through this assignment, I explored common errors in Spring Boot applications and learned how to correct them using appropriate framework features and programming practices.

The assignment helped strengthen my understanding of:

- Spring Boot application configuration.
- Spring annotations and Bean registration.
- Dependency Injection and Inversion of Control.
- Resolving Bean ambiguity.
- Spring Data JPA and entity mapping.
- Repository interfaces and derived query methods.
- JDBC security and resource management.
- REST API development and HTTP response handling.

Understanding these concepts is important for developing maintainable, secure, and reliable Java applications using the Spring Boot framework.

---

**End of Assignment**
