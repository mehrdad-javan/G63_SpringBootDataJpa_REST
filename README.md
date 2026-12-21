![Lexicon Logo](https://lexicongruppen.se/media/wi5hphtd/lexicon-logo.svg)

# Spring Boot & Spring Data JPA

## Table of Contents

- [1 – Spring Boot Fundamentals](#1--spring-boot-fundamentals)
- [2 – Database & JPA Basics](#2-database--jpa-basics)
- [3 – Spring Data JPA](#3--spring-data-jpa)
- [4 – Entity Relationships](#4--entity-relationships)
  - [4.1 One-to-One Mapping](#41-one-to-one-mapping)
  - [4.2 One-to-Many Mapping](#42-one-to-many-mapping)
  - [4.3 Many-to-One Mapping](#43-many-to-one-mapping)
  - [4.4 Many-to-Many Mapping](#44-many-to-many-mapping)
  - [4.5 Fetch Types (Lazy & Eager)](#45-fetch-types-lazy--eager)
  - [4.6 Cascade Types](#46-cascade-types)
  - [4.7 Orphan Removal](#47-orphan-removal)
- [5 – OPTIONAL: Advanced JPA](#5--optional-advanced-jpa)
  - [5.1 Transactions & @Transactional](#51-transactions--transactional)
  - [5.2 Projections](#52-projections)
  - [5.3 DTO Mapping](#53-dto-mapping)
  - [5.4 Auditing](#54-auditing)
  - [5.5 Optimistic & Pessimistic Locking](#55-optimistic--pessimistic-locking)
- [6 – OPTIONAL: Testing](#6--optional-testing)
  - [6.1 Unit Testing with JUnit](#61-unit-testing-with-junit)
  - [6.2 Repository Testing](#63-repository-testing)

---

## 1 – Spring Boot Fundamentals

![How Spring Boot fits together](images/spring-boot-overview.svg)

Spring Boot is a framework that makes it **easy and fast** to build Java applications using Spring.

Instead of spending a lot of time on configuration, Spring Boot gives you **ready-to-use defaults**, so you can focus on writing business logic.

In simple words:
> **Spring Boot helps you create Spring applications with less setup and less configuration.**

Spring Boot follows the idea of **"Opinionated Configuration"**, which means:
> Spring Boot chooses sensible default settings for you, but you can change them whenever you want.

### Spring Boot vs Spring Framework

Think of the relationship like this: **Spring Framework is the engine, and Spring Boot is the car built around it.**


The **Spring Framework** provides the core infrastructure for Java applications (like Dependency Injection and IoC). It
is powerful but requires a lot of manual work to set up.

**Spring Boot** is not a replacement for Spring. It is a tool built on top of it that makes it faster and easier to use.
It handles the "boring" configuration parts for you automatically.
---

### Why do we need Spring Boot?

Before Spring Boot, creating enterprise applications was challenging and time-consuming.
Developers had to:

**1. Manually connect web, database, and security layers**

A Spring application is made of separate parts: one for handling web requests, one for talking to the database, and one
for security. Before Spring Boot, you had to wire these parts together yourself and tell each one about the others. If
you forgot a step, that part simply didn't work. For example, your security rules were never applied, and you got no
error to tell you why.

✅ *With Spring Boot:* add the feature you want, and it is connected to the rest of the application automatically.

**2. Download dependencies manually & find compatible library versions**

Building a simple web application with a database needs many libraries: Spring itself, Hibernate, a JSON library, a
database driver, logging, and more. You had to find each one, add it to your project, and pick a version number for
every single one.

✅ *With Spring Boot:* you add one *starter* per feature (for example "web" or "data-jpa"), and it brings in everything
that feature needs. You don't pick any version numbers.

**3. Configure the server (Tomcat) yourself**

A web application needs a web server to run. Before Spring Boot, you installed Tomcat separately, configured it, packaged
your app into a special file (a WAR), and copied it into the server. Every developer and every server machine had to repeat
these steps.

✅ *With Spring Boot:* the server is built into your application. You run it like any other Java program, and it starts
its own server.

**4. Write large amounts of XML or Java configuration**

Every part of Spring had to be described in configuration files. Just connecting to a database could take dozens of lines
of setup that looked the same in almost every project, and the setup for the web and security parts came on top of that.

✅ *With Spring Boot:* you only write the things that are specific to *your* project, such as the database address,
username and password. Spring Boot fills in the rest with sensible defaults.

**5. Fix version conflicts**

Libraries depend on other libraries. If two of them needed different versions of the same library, the project might
build fine and then crash at runtime with confusing errors. Finding which library caused the problem could take hours.

✅ *With Spring Boot:* each Spring Boot version comes with a list of library versions that have been tested together, so
these conflicts are very rare.

Spring Boot follows an **opinionated approach**, meaning it makes smart default choices for you.

- Automatically sets up features based on dependencies
- Includes an embedded server
- Lets you start the app with one click

> You focus on **business logic**, not configuration.

### Creating First Spring Boot Project

The easiest way to start is via [Spring Initializr](https://start.spring.io/):

1. **Project:** Maven or Gradle.
2. **Language:** Java.
3. **Spring Boot Version:** Use the latest stable version.
4. **Project Metadata:** Group, Artifact, Name, Description, Package name.
5. **Java Version:** 25 (Recommended).
6. **Dependencies:** Add `Spring Web`, `Spring Data JPA`, `MySQL Database`, `H2 Database`, etc.
7. Click **Generate** to download the ZIP, then extract and open it in your IDE (IntelliJ, Eclipse, VS Code).

#### What do these dependencies do?

Think of dependencies as **tools you add to your project**. Each one gives your application a new ability.

- **Spring Web**
  Lets your application **receive requests from the internet** and send back answers. This is what you need to build a
  REST API that a browser, a mobile app or Postman can call. It also includes an embedded Tomcat server, so your app
  can run on its own (for example on `http://localhost:8080`).

- **Spring Data JPA**
  Lets your application **save and read data from a database using Java objects** instead of writing SQL by hand.
  You describe your data as Java classes (entities), and Spring Data JPA, with Hibernate behind the scenes, turns them
  into tables and queries for you.

- **MySQL Driver** (listed as *MySQL Driver* in Spring Initializr)
  The **"translator" between Java and a MySQL database**. Spring Data JPA knows *what* to ask the database, and the
  driver knows *how* to talk to MySQL specifically. You use it when your data should be stored in a real MySQL server.

- **H2 Database**
  A **small, lightweight database that runs inside your application**. You don't need to install anything, so it's
  great for learning, quick experiments and tests. By default it lives in memory, which means the data disappears when
  the application stops.

> **In short:** *Spring Web* lets people talk to your app, *Spring Data JPA* lets your app talk to a database, and
> *MySQL* or *H2* is the database it talks to.


### Project Structure Explained

A typical Spring Boot project follows this structure:

- `src/main/java`: Contains the main Java source code.
  - `...application.java`: The entry point (Main class with `@SpringBootApplication`).
- `src/main/resources`:
  - `static/`: For static assets (HTML, CSS, JS).
  - `templates/`: For server-side templates (Thymeleaf).
  - `application.properties` / `yml`: Configuration files.
- `src/test/java`: Contains unit and integration tests.
- `pom.xml` (Maven) or `build.gradle`: Manages dependencies and build settings.

### Spring Boot Starters

Spring Boot Starters are **predefined dependency bundles** that group together everything needed to support a specific feature in a Spring Boot application.

Instead of searching for individual libraries and managing compatible versions yourself, you simply add **one starter dependency**, and Spring Boot automatically includes all the required components behind the scenes.

This approach:

- Reduces configuration and setup time
- Prevents version conflicts between libraries
- Keeps the `pom.xml` or `build.gradle` file clean and readable
- Ensures that all included libraries work well together

For example:

- `spring-boot-starter-web` includes Spring MVC, embedded Tomcat, JSON processing, and validation.
- `spring-boot-starter-data-jpa` includes Hibernate, Spring Data JPA, and database integration.
- `spring-boot-starter-test` includes JUnit, Mockito, and Spring Test utilities.

In short, **Starters allow you to enable complex functionality by adding a single dependency**, so you can focus on building application logic instead of assembling libraries.`

### application.properties & application.yml

Used to configure application-specific settings like database connections, server ports, and logging.

- **Properties format:** `server.port=8080`
- **YAML format:**
  ```yaml
  server:
    port: 8080
  ```

### Auto Configuration

**Auto Configuration** is one of Spring Boot’s core features.  
It automatically configures your application based on:

- The **dependencies** present on the classpath
- The **existing configuration** in `application.properties` / `application.yml`
- Sensible **default settings**

Instead of manually defining dozens of beans, Spring Boot *intelligently guesses* what you need and sets it up for you.

---

#### How Auto Configuration Works

At startup, Spring Boot:

1. Scans the **classpath** (your Maven/Gradle dependencies)
  - **classpath**: Where Java looks to find your code and libraries.
2. Checks for **known libraries** (Web, JPA, Security, DataSource, etc.)
3. Applies matching **auto-configuration classes**
4. Backs off if you already defined your own configuration

> **“If Spring Boot sees a dependency, it tries to configure it automatically.”**

#### 🔹 Example 1: MySQL Auto Configuration

Add the MySQL driver dependency:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
</dependency>
```
Add database settings in application.properties:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/event_db
spring.datasource.username=root
spring.datasource.password=1234

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

```
**What Spring Boot does automatically:**

- Detects MySQL driver on the classpath
- Creates a `DataSource` bean
- Configures Hibernate
- Creates `EntityManagerFactory`
- Enables transaction management

You do **not** need to write any configuration classes.

### Running Spring Boot Application

1. **From IDE:** Right-click the class with `@SpringBootApplication` and select "Run".
2. **From Terminal (Maven):** `mvn spring-boot:run`
3. **From JAR:**
   ```bash
   mvn clean package
   java -jar target/your-app-name.jar
   ```

---

## 2 Database & JPA Basics

### 2.1 What is ORM?

**Object-Relational Mapping (ORM)** is a technique that lets you save and read database data using normal Java
objects, instead of writing SQL yourself.

![ORM maps Java objects to database tables](images/orm-overview.svg)

- **The Problem:** Java and databases store data in different ways.
  In Java, data lives in **objects**, for example a `User` object with a name and an email.
  In a database, data lives in **tables**, where each row is one record and each column is one piece of information.
  Without ORM, you have to write SQL by hand to turn a `User` object into a table row when saving, and to turn a row
  back into a `User` object when reading.

![Without ORM: you map the fields and write and run the SQL by hand](images/orm-problem.svg)

- **The Solution:** ORM does this conversion for you. You tell it once that the `User` class belongs to the `users`
  table and that each field belongs to a column, by adding small labels (annotations) to your class. After that, you just work with Java objects, and ORM writes the SQL
  behind the scenes.
  - a **class** becomes a **table** (`User` → `users`)
  - a **field** becomes a **column** (`email` → `email`)
- an **object** becomes a **row** (one user = one row)

![With ORM: you call one method and the ORM maps the data and runs the SQL for you](images/orm-solution.svg)


#### ORM tools in Java

ORM is an idea. To use it, you need a tool that does the work. Popular ORM tools for Java are
**Hibernate** (the most used), **EclipseLink** and **OpenJPA**.

In the past, each tool had its own annotations and methods. Code written for one tool didn't work with
another, so switching tools meant rewriting your code.

To solve this, Java created **one common standard** that all these tools follow. That standard is **JPA**.

### 2.2 Introduction to JPA

![JPA is the standard; Hibernate, EclipseLink and OpenJPA implement it](images/jpa-overview.svg)

**Jakarta Persistence API (JPA)** (formerly Java Persistence API) is that standard: a **specification** (a set of rules and interfaces) for ORM in Java.

- It is **not** a tool or a library itself. It is a document that describes how to manage relational data in Java applications.
- It provides a standard way to map Java objects to database tables.
- Since it's a specification, you need an **implementation** (like Hibernate) to actually use it.

### 2.3 Hibernate: the implementation behind JPA

**Hibernate** is the most popular JPA implementation, and the one Spring Boot uses by default.
JPA defines the rules, and Hibernate does the actual work: it creates the tables, writes the SQL and
runs it against the database.

You don't need to install or configure it yourself. When you add `spring-boot-starter-data-jpa`,
Hibernate is included automatically.

You will still see its name in a few places:
- **Configuration:** settings like `spring.jpa.hibernate.ddl-auto=update`
- **Console:** with `spring.jpa.show-sql=true`, the generated SQL is printed as `Hibernate: select ...`
- **Error messages:** some errors come from Hibernate, for example `LazyInitializationException`

> **Tip:** Always import annotations from `jakarta.persistence.*` (JPA), not from `org.hibernate.*`.
> Your code then follows the standard and doesn't depend on Hibernate directly.

### 2.4 Entities & Tables

Now we know the pieces: **JPA** is the standard, and **Hibernate** does the work. But Hibernate still needs to know
*which* of your classes should be saved in the database, and *how* they map to tables.

You tell the ORM this **once**, by adding small labels (annotations) to your class. In JPA, a class
labelled this way is called an **Entity**:

- the **entity class** maps to a **table** (`User` → `users`)
- each **field** maps to a **column** (`firstName` → `first_name`)
- each **object** of the class is one **row** in that table

**Key Annotations:**
- `@Entity`: Marks the class as a JPA entity (mapped to a table).
- `@Table`: (Optional) Specifies the table name in the database.
- `@Id`: Marks the field that serves as the Primary Key.
- `@Column`: (Optional) Customizes the column mapping (name, length, nullability).

**Example:**
```java
@Entity
@Table(name = "users")
public class User {
    @Id
    private Long id;
    
    @Column(name = "first_name", nullable = false)
    private String firstName;
    
    private String email; // Automatically mapped to a column named 'email'
}
```

### 2.5 Primary Key Strategies

JPA uses the `@GeneratedValue` annotation to define how the primary key should be created.

1.  **IDENTITY**: The database handles the increment (e.g., `AUTO_INCREMENT` in MySQL).
2.  **SEQUENCE**: Uses a database sequence object (common in Oracle and PostgreSQL).
3.  **TABLE**: Uses a separate table to keep track of the next ID (rarely used now).
4.  **AUTO**: The default. JPA chooses the best strategy based on the database dialect.

**Example:**
```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
```

---

## 3 – Spring Data JPA

### 3.1 What is Spring Data JPA?

![Spring Data JPA sits on top of JPA and Hibernate](images/spring-data-jpa-overview.svg)

So far, we have mapped our classes to tables using entities. The next question is: **how do we actually save and read
them?**

With plain JPA, you use the `EntityManager`. It has methods like `persist()` to save, `find()` to read and `remove()` to
delete. This works, but you end up writing the same kind of class again and again: one for `User`, one for `Order`, one
for `Product`, each with the same save, find, find-all and delete methods.

**Spring Data JPA** removes this repetition. It is a Spring project that sits **on top of JPA and Hibernate**:

> **Your code** → **Spring Data JPA** (repositories) → **JPA** (the standard) → **Hibernate** (does the work) → **Database**

- **The Problem:** Even with JPA, you still have to write a lot of repetitive "boilerplate" code for every entity (save,
  findById, delete, etc.).
- **The Solution:** With Spring Data JPA, you only write a repository **interface**. You don't write the implementation:
  Spring Data JPA creates it for you when the application starts, and uses JPA and Hibernate behind the scenes.

### 3.2 Repository Pattern

The **Repository Pattern** is a design pattern that separates the logic that retrieves data from the business logic that acts on that data.

- **Centralized Data Access:** All database operations for a specific entity are in one place.
- **Decoupling:** Your business logic doesn't need to know how the data is stored or retrieved.
- **Easier Testing:** You can easily mock repositories for unit testing.

### 3.3 CrudRepository vs JpaRepository

Spring Data JPA provides several interfaces that you can extend. The most common are:

1.  **CrudRepository**: Provides basic CRUD (Create, Read, Update, Delete) operations.
2.  **PagingAndSortingRepository**: Extends `CrudRepository` and adds methods for pagination and sorting.
3.  **JpaRepository**: Extends `PagingAndSortingRepository`. It provides JPA-specific methods (like `flush()` to send changes to the DB immediately and `deleteInBatch()`).

> **Tip:** In most Spring Boot projects, we use **JpaRepository** because it offers the most features.

### 3.4 Creating Repository Interfaces

To create a repository, you just need to define an interface that extends `JpaRepository`.

**Example:**
```java
public interface UserRepository extends JpaRepository<User, Long> {
    // No code needed! Basic CRUD methods are already included.
}
```
- `User`: The entity type.
- `Long`: The type of the Primary Key (`@Id`).

### 3.5 Derived Query Methods

One of the coolest features! You can define query methods simply by naming them according to a specific convention. Spring Data JPA parses the method name and generates the SQL automatically.

**Examples:**
```java
// findBy + PropertyName
List<User> findByFirstName(String name);

// findBy + PropertyName + Keyword + PropertyName
List<User> findByFirstNameAndEmail(String name, String email);

// findBy + PropertyName + Comparison
List<User> findByAgeGreaterThan(int age);

// findBy + PropertyName + Containing (Like)
List<User> findByEmailContaining(String keyword);
```

### 3.6 Custom JPQL Queries

If a query is too complex for a method name, you can use the `@Query` annotation with **JPQL** (Java Persistence Query Language). JPQL works with Java objects and fields rather than table names and columns.

**Example:**
```java
@Query("SELECT u FROM User u WHERE u.email LIKE %:suffix")
List<User> findUsersWithEmailEndingWith(@Param("suffix") String suffix);
```

### 3.7 Native Queries

Sometimes you need to use features specific to a certain database (like MySQL or PostgreSQL). You can write **Native SQL** queries using the same `@Query` annotation.

**Example:**
```java
@Query(value = "SELECT * FROM users WHERE created_at > NOW() - INTERVAL 1 DAY", nativeQuery = true)
List<User> findNewUsersNative();
```

### 3.8 Paging & Sorting

Spring Data JPA makes it very easy to handle large amounts of data using the `Pageable` and `Sort` interfaces.

**Sorting Example:**
```java
List<User> users = repository.findAll(Sort.by("firstName").ascending());
```

**Paging Example:**
```java
Pageable pageable = PageRequest.of(0, 10, Sort.by("email"));
Page<User> userPage = repository.findAll(pageable);

List<User> content = userPage.getContent(); // The actual data
long totalElements = userPage.getTotalElements(); // Total rows in DB
```

---

## 4 – Entity Relationships

In the real world, data is related. A user has a profile, an event has many participants (users), and a user can participate in multiple events. JPA allows us to map these relationships using annotations.

### 4.1 One-to-One Mapping

Used when one entity is associated with exactly one other entity.

- **Example:** A `User` has one `UserProfile`.
- **Annotation:** `@OneToOne`

#### Unidirectional or bidirectional?

![Unidirectional: one side knows the other. Bidirectional: both sides know each other.](images/one-to-one-direction.svg)

Imagine that Anna is a `User`, and she has a `UserProfile` with her nickname and address:

- **Unidirectional (one way):** the profile knows that it belongs to Anna, but Anna's `User` object doesn't know about
  the profile. If you have the profile, you can find Anna. If you only have Anna, you can't get to her profile.
- **Bidirectional (both ways):** the profile knows that it belongs to Anna, and Anna's `User` object also knows her
  profile. You can start from either one and find the other.

**Unidirectional:** only `UserProfile` has a field for the other class.

```java
@Entity
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id") // creates the foreign key column
    private User user;
}
```

**Bidirectional:** keep the code above, and add a field in `User`.

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "user") // "user" is the field name in UserProfile
    private UserProfile profile;
}
```

`mappedBy = "user"` means: *"This is the same relationship as the `user` field in `UserProfile`. Don't create a second
foreign key."*

**The database is the same in both cases:** one foreign key, `user_id`, in the `user_profile` table. The direction only
decides which Java object can reach the other.

#### Which one should I use?

Ask: **"Do I need to go from the user to the profile in my code?"**

- **No:** use unidirectional. It is simpler, so start here.
- **Yes:** use bidirectional. For example, you show a user's page with their profile, or deleting a user should also
  delete the profile.

> **Remember:** in a bidirectional relationship, set both sides: `user.setProfile(profile)` and `profile.setUser(user)`.

### 4.2 One-to-Many Mapping

Used when one entity is associated with multiple instances of another entity.

- **Example:** One `Category` has many `Products`.
- **Annotation:** `@OneToMany`
- Usually used with `mappedBy` to make the relationship bidirectional.

### 4.3 Many-to-One Mapping

The most common relationship. Multiple instances of an entity are associated with one instance of another entity.

- **Example:** Many `Events` belong to one `Organizer` (User).
- **Annotation:** `@ManyToOne`

```java
@Entity
public class Event {
    @ManyToOne
    @JoinColumn(name = "organizer_id")
    private User organizer;
}
```

### 4.4 Many-to-Many Mapping

Used when multiple instances of an entity are associated with multiple instances of another entity. This requires a **Join Table**.

- **Example:** Many `Users` participate in many `Events`.
- **Annotation:** `@ManyToMany`

```java
@Entity
public class Event {
    @ManyToMany
    @JoinTable(
        name = "event_participants",
        joinColumns = @JoinColumn(name = "event_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> participants;
}
```

### 4.5 Fetch Types (Lazy & Eager)

This defines **when** the related data should be loaded from the database.

1.  **EAGER**: The related data is loaded immediately along with the main entity.
  - Default for: `@OneToOne`, `@ManyToOne`.
2.  **LAZY**: The related data is loaded only when you actually call the getter method (e.g., `user.getUserProfile()`).
  - Default for: `@OneToMany`, `@ManyToMany`.
  - **Recommendation:** Use LAZY as much as possible to improve performance.

### 4.6 Cascade Types

Cascading allows you to propagate operations (like save or delete) from a parent entity to its children.

- `PERSIST`: Saving the parent also saves the child.
- `REMOVE`: Deleting the parent also deletes the child.
- `ALL`: Applies all cascade operations.

### 4.7 Orphan Removal

A JPA-specific feature (`orphanRemoval = true`). If a child entity is removed from the parent's collection, it is automatically deleted from the database.

> **Tip:** Be careful with `CascadeType.REMOVE` and `orphanRemoval`. They are powerful but can lead to accidental data loss if not used correctly!

---

## 5 – Advanced JPA

### 5.1 Transactions & @Transactional

A **Transaction** is a unit of work that should either succeed completely or fail completely. Spring uses the `@Transactional` annotation to manage this.

- **ACID Properties:** Atomic, Consistent, Isolated, Durable.
- **Rollback:** By default, Spring rolls back the transaction if a **RuntimeExpression** (unchecked) occurs.
- **Usage:** You can apply it to a class or a specific method (usually in the Service layer).

```java
@Service
public class EventService {
    @Transactional
    public void addParticipant(Event event, User user) {
        // If any step fails, everything is rolled back
        eventRepository.save(event);
        userRepository.save(user);
    }
}
```

### 5.2 Projections

Sometimes you don't need all the columns of an entity. **Projections** allow you to fetch only specific data, which improves performance.

- **Interface-based Projection:** Define an interface with getter methods.

```java
public interface UserNameView {
    String getFirstName();
    String getLastName();
}

// In Repository
List<UserNameView> findByEmail(String email);
```

### 5.3 DTO Mapping

**Data Transfer Objects (DTOs)** are objects used to carry data between layers (e.g., from the API to the Service).

- **Why use DTOs?**
  - Hide internal database structure.
  - Reduce the size of the data sent over the network.
  - Avoid circular references in JSON.

- **How to map?** You can map manually, use a library like ModelMapper/MapStruct, or use Java **Records**.

```java
public record UserDTO(String name, String email) {}

// Manual Mapping
UserDTO dto = new UserDTO(user.getName(), user.getEmail());
```

### 5.4 Auditing

JPA Auditing automatically tracks when an entity was created or modified and by whom.

**Common Annotations:**
- `@CreatedDate`: Stores the creation timestamp.
- `@LastModifiedDate`: Stores the last update timestamp.
- `@CreatedBy` / `@LastModifiedBy`: Stores the user who performed the action (requires Spring Security).

**Setup:**
1. Add `@EnableJpaAuditing` to a configuration class.
2. Add `@EntityListeners(AuditingEntityListener.class)` to your entity.

### 5.5 Optimistic & Pessimistic Locking

Used to handle **concurrency** when multiple users try to update the same data at the same time.

1.  **Optimistic Locking**: Assumes no conflict will happen. Uses a `@Version` column. If the version changes while you are editing, an exception is thrown.
  - **Annotation:** `@Version`
2.  **Pessimistic Locking**: Locks the database row so no one else can read or write until the transaction is finished.
  - **Annotation:** `@Lock(LockModeType.PESSIMISTIC_WRITE)`

---

## 6 – Testing

Testing is a crucial part of the development lifecycle. It ensures that your code works as expected and prevents regressions when you make changes.

### 6.1 Unit Testing with JUnit

**JUnit 5** is the standard testing framework for Java. A unit test focuses on a single "unit" of code (usually a method) in isolation.

- **Core Annotations:**
  - `@Test`: Marks a method as a test case.
  - `@BeforeEach`: Runs before every test method (used for setup).
  - `@AfterEach`: Runs after every test method (used for cleanup).
  - `@DisplayName`: Provides a custom name for the test.

- **Assertions:** Used to verify results.
  - `assertEquals(expected, actual)`
  - `assertTrue(condition)`
  - `assertThrows(Exception.class, () -> logic)`

### 6.2 Repository Testing

Spring Boot provides `@DataJpaTest` for testing the persistence layer.

- **Features:**
  - Configures an in-memory database (like H2).
  - Scans for `@Entity` classes and Spring Data Repositories.
  - **Transactional:** Tests are rolled back by default, so they don't affect the database.

```java
@DataJpaTest
class UserRepositoryTest {
    @Autowired
    private UserRepository repository;

    @Test
    void testSaveAndFind() {
        User user = new User("User1", "user1@example.com");
        repository.save(user);
        
        Optional<User> found = repository.findByEmail("user1@example.com");
        assertTrue(found.isPresent());
    }
}
```
