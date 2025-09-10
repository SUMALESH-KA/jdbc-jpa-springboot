# Spring Boot Database Tutorial

This project demonstrates how to use a database in Spring Boot with **three different approaches**:

1. **Spring JDBC**
2. **JPA with Hibernate**
3. **Spring Data JPA**

## 🚀 What You Will Learn
- How to add database connection in a Spring Boot application  
- How to run database CRUD operations (SQL) with JDBC & JPA  
- The difference between **JDBC** and **JPA**

## 🔎 JDBC vs JPA

### JDBC
- Low-level standard for working with databases.  
- Executes **raw SQL queries** and returns raw data.  
- We need to manually map query results to Java objects.

### JPA
- **Object Relational Mapping (ORM)** standard.  
- Maps Java classes to database tables.  
- Allows performing SQL operations via **Java methods** without writing raw queries.  

### Hibernate
- JPA is just an **interface**.  
- **Hibernate** is the most popular **implementation** of JPA.  
- Other implementations: EclipseLink, Apache OpenJPA.


## ⚙️ Configuring Database in Spring Boot

Add the following dependencies to your **pom.xml**:

```xml
<dependency>
   <groupId>org.springframework.boot</groupId>
   <artifactId>spring-boot-starter-jdbc</artifactId>
</dependency>

<dependency>
   <groupId>org.springframework.boot</groupId>
   <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<dependency>
   <groupId>org.postgresql</groupId>
   <artifactId>postgresql</artifactId>
   <scope>runtime</scope>
</dependency>
```


---

## ⚙️ application.properties

```properties
# PostgreSQL connection settings
spring.datasource.url=jdbc:postgresql://localhost:5432/database_name
spring.datasource.username=your_database_username
spring.datasource.password=your_database_password
spring.datasource.driver-class-name=org.postgresql.Driver

# HikariCP settings
spring.datasource.hikari.minimumIdle=5
spring.datasource.hikari.maximumPoolSize=20
spring.datasource.hikari.idleTimeout=30000
spring.datasource.hikari.maxLifetime=2000000
spring.datasource.hikari.connectionTimeout=30000
spring.datasource.hikari.poolName=HikariPoolBooks

# JPA settings
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.jdbc.batch_size=15
spring.jpa.properties.hibernate.order_inserts=true
spring.jpa.properties.hibernate.generate_statistics=true
```

## 🗄️ Database Setup

Create a table named **stories**:

```sql
CREATE TABLE IF NOT EXISTS stories
(
    id         serial PRIMARY KEY,
    title      TEXT,
    body       TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## 🗄️ Project Structure (for JDBC)

```swift
src/main/java/com/example/springdbdemo/
├── controller/
│   └── StoryController.java
├── model/
│   └── Story.java
├── repository/
│   ├── StoryRepository.java
│   └── StoryRepositoryImpl.java
├── rowmapper/
│   └── StoryRowMapper.java
└── service/
    └── StoryService.java
```

## Step-by-Step (JDBC Implementation)

## 1. Model Class
```java
@Data
public class Story {
    private Long id;
    private String title;
    private String body;
    private Timestamp createdAt;
}
```

## 2. RowMapper
```java
public class StoryRowMapper implements RowMapper<Story> {
    @Override
    public Story mapRow(ResultSet rs, int rowNum) throws SQLException {
        Story story = new Story();
        story.setId(rs.getLong("ID"));
        story.setTitle(rs.getString("TITLE"));
        story.setBody(rs.getString("BODY"));
        story.setCreatedAt(rs.getTimestamp("CREATED_AT"));
        return story;
    }
}
```

## 3. Repository
```java
public interface StoryRepository {
    Story findStoryById(Long storyId);
    List<Story> getAllStories();
    boolean createStory(Story story);
}
```

## 4. Implementation
```java
@Repository
public class StoryRepositoryImpl implements StoryRepository {
    private final JdbcTemplate jdbcTemplate;
    private final StoryRowMapper storyRowMapper = new StoryRowMapper();

    public StoryRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Story findStoryById(Long storyId) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM stories WHERE ID = ?",
            storyRowMapper,
            storyId
        );
    }

    @Override
    public List<Story> getAllStories() {
        return jdbcTemplate.query("SELECT * FROM stories", storyRowMapper);
    }

    @Override
    public boolean createStory(Story story) {
        return jdbcTemplate.update(
            "INSERT INTO stories(title, body) VALUES (?, ?)",
            story.getTitle(),
            story.getBody()
        ) > 0;
    }
}
```

## 4. Service
```java
@Service
public class StoryService {
    private final StoryRepository storyRepository;

    public StoryService(StoryRepository storyRepository) {
        this.storyRepository = storyRepository;
    }

    public Story findById(Long id) { return storyRepository.findStoryById(id); }
    public List<Story> getAllStories() { return storyRepository.getAllStories(); }
    public boolean createStory(Story story) { return storyRepository.createStory(story); }
}
```

## 5. Controller
```java
@RestController
@RequestMapping("/rest/story")
public class StoryController {
    private final StoryService storyService;

    public StoryController(StoryService storyService) {
        this.storyService = storyService;
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Story> findStoryById(@PathVariable Long id) {
        return ResponseEntity.ok(storyService.findById(id));
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Story>> getAllStories() {
        return ResponseEntity.ok(storyService.getAllStories());
    }

    @PostMapping("/create")
    public ResponseEntity<String> createStory(@RequestBody Story story) {
        storyService.createStory(story);
        return ResponseEntity.ok("Created new story");
    }
}
```

## 🏃 Running the Application

- Start PostgreSQL and create the stories table.

- Update application.properties with your database username and password.

- Run the application:

- ./mvnw spring-boot:run

# 📚 DBConnectivity API Endpoints

## 👤 UserController
- **POST** `/api/users/register` → Register a new user  
- **POST** `/api/users/login` → Login with email and password  
- **GET** `/api/users/{id}` → Get user by ID  
- **GET** `/api/users` → Get all users  

## 📝 StoryController
- **POST** `/api/stories` → Create a new story  
- **GET** `/api/stories` → Get all stories  
- **GET** `/api/stories/{id}` → Get story by ID  
- **PUT** `/api/stories/{id}` → Update a story  
- **DELETE** `/api/stories/{id}` → Delete a story  
- **PUT** `/api/stories/{id}/publish` → Publish a story  

## 💬 CommentController
- **POST** `/api/stories/{storyId}/comments` → Add a comment to a story  
- **GET** `/api/stories/{storyId}/comments` → Get comments for a story  
- **DELETE** `/api/comments/{id}` → Delete a comment  








