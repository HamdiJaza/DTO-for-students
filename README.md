# DTO Project - Student Management System

## Overview

This is a Spring Boot REST API application that demonstrates the **Data Transfer Object (DTO)** design pattern. The project is built using Java 17 and showcases best practices for separating domain entities from API contracts through DTOs, along with automatic mapping using MapStruct.

## Project Architecture

### Architecture Layers

The project follows a **layered architecture pattern** with clear separation of concerns:

```
┌─────────────────────────────────────────────────────────┐
│                  Controllers Layer                       │
│         (REST API Endpoints - HTTP Requests)            │
└──────────────────────┬──────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────┐
│                   Services Layer                         │
│       (Business Logic & Data Processing)                │
└──────────────────────┬──────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────┐
│                 Mappers Layer                            │
│      (Entity ↔ DTO Conversion - MapStruct)             │
└──────────────────────┬──────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────┐
│            Repository/Data Access Layer                  │
│          (Database Operations - Spring Data JPA)         │
└──────────────────────┬──────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────┐
│                   Database                               │
│                   (MySQL)                                │
└─────────────────────────────────────────────────────────┘
```

### Project Structure

```
src/main/java/tn/esprit/dto/
├── controllers/          # REST Controllers - Handle HTTP requests
│   ├── ProjetController.java
│   ├── EquipeController.java
│   ├── EntrepriseController.java
│   └── ProjetDetailController.java
│
├── services/             # Business Logic Layer
│   ├── IProjetService.java (Interface)
│   ├── ProjetServiceImpl.java
│   ├── IEquipeService.java
│   ├── EquipeServiceImpl.java
│   ├── IEntrepriseService.java
│   ├── EntrepriseServiceImpl.java
│   ├── IProjetDetailService.java
│   └── ProjetDetailServiceImpl.java
│
├── mappers/              # DTO Mappers - Automatic Entity/DTO Conversion
│   ├── ProjetMapper.java
│   ├── EquipeMapper.java
│   ├── EntrepriseMapper.java
│   └── ProjetDetailMapper.java
│
├── dto/                  # Data Transfer Objects - API Contracts
│   ├── ProjetDTO.java
│   ├── EquipeDTO.java
│   ├── EntrepriseDTO.java
│   └── ProjetDetailDTO.java
│
├── entities/             # Domain Entities - Database Models
│   ├── Projet.java
│   ├── Equipe.java
│   ├── Entreprise.java
│   └── ProjetDetail.java
│
├── repositories/         # Data Access Objects
│   ├── ProjetRepository.java
│   ├── EquipeRepository.java
│   ├── EntrepriseRepository.java
│   └── ProjetDetailRepository.java
│
└── DtoApplication.java   # Spring Boot Application Entry Point
```

## Core Concepts

### 1. **Entities** (Domain Models)
Entities represent the actual database tables. They are JPA-annotated Java classes that map directly to the database structure.

**Example: Projet.java**
- Contains business logic and relationships
- Persisted to the database
- May contain sensitive information or implementation details

### 2. **DTOs** (Data Transfer Objects)
DTOs define the contract between the backend API and clients. They control what data is exposed to the outside world.

**Benefits:**
- Hide internal implementation details
- Provide versioning capability for APIs
- Control what fields are exposed to clients
- Decouple API contracts from database schema

### 3. **Mappers** (Object Transformation)
Mappers handle the conversion between Entities and DTOs automatically using MapStruct.

**Benefits:**
- Automatic code generation at compile-time
- Type-safe conversions
- Eliminates manual mapping boilerplate code
- Performance optimized

### 4. **Services** (Business Logic)
Services implement the core business logic and orchestrate operations between repositories and controllers.

**Responsibilities:**
- Data validation
- Business rule enforcement
- Transactional management
- Repository coordination

### 5. **Controllers** (REST API Endpoints)
Controllers expose HTTP endpoints that accept DTOs as input and return DTOs as output.

**HTTP Endpoints Example:**
- `POST /projets` - Create a new project
- `GET /projets` - Retrieve all projects
- `GET /equipes` - Retrieve all teams
- etc.

## Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Java** | 17 | Programming Language |
| **Spring Boot** | 3.5.3 | Application Framework |
| **Spring Data JPA** | Latest | ORM & Database Access |
| **MapStruct** | 1.5.5 | Object Mapping |
| **MySQL** | 8.0+ | Relational Database |
| **Lombok** | Latest | Code Generation Annotations |
| **Maven** | 3.6+ | Build Tool |

## Getting Started

### Prerequisites

- **Java 17** or higher installed
- **MySQL 8.0** or higher running locally
- **Maven 3.6** or higher installed
- IDE: IntelliJ IDEA or Eclipse (optional but recommended)

### Installation & Setup

#### 1. Clone or Extract the Project
```bash
cd "DTO for students"
```

#### 2. Configure Database Connection
Edit `src/main/resources/application.properties`:

```properties
# MySQL Connection (Default Configuration)
spring.datasource.url=jdbc:mysql://localhost:3307/dto?useUnicode=true&useJDBCCompliantTimezoneShift=true&createDatabaseIfNotExist=true&useLegacyDatetimeCode=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update     # Automatically create/update tables
spring.jpa.show-sql=true                  # Log SQL queries

# Server Configuration
server.port=8077
```

**Notes:**
- The database will be automatically created if it doesn't exist
- Port: `8077` (adjust if needed)
- Username: `root` (MySQL default)
- Password: Leave empty or set your own

#### 3. Build the Project
```bash
mvn clean install
```

#### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8077`

## API Usage Examples

### Create a New Project
```bash
curl -X POST http://localhost:8077/projets \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Mobile App Development"
  }'
```

### Get All Projects
```bash
curl http://localhost:8077/projets
```

### Create a New Team
```bash
curl -X POST http://localhost:8077/equipes \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Backend Team"
  }'
```

### Create a New Company
```bash
curl -X POST http://localhost:8077/entreprises \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Tech Solutions Inc"
  }'
```

## Development Workflow

### Adding a New Feature

**Step 1: Create Entity**
```java
@Entity
@Getter @Setter
public class YourEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // ... fields
}
```

**Step 2: Create DTO**
```java
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class YourDTO {
    private Long id;
    // ... fields
}
```

**Step 3: Create Mapper**
```java
@Mapper(componentModel = "spring")
public interface YourMapper {
    YourDTO toDTO(YourEntity entity);
    YourEntity toEntity(YourDTO dto);
    List<YourDTO> toDTOs(List<YourEntity> entities);
}
```

**Step 4: Create Repository**
```java
@Repository
public interface YourRepository extends JpaRepository<YourEntity, Long> {
}
```

**Step 5: Create Service Interface & Implementation**
```java
public interface IYourService {
    YourDTO addYour(YourDTO dto);
    List<YourDTO> getAllYours();
    // ...
}
```

**Step 6: Create Controller**
```java
@RestController
@RequestMapping("/yours")
@RequiredArgsConstructor
public class YourController {
    private final IYourService yourService;
    // ... endpoints
}
```

## Key Design Patterns

### 1. **DTO Pattern**
Separates API contracts from domain models, providing flexibility and security.

### 2. **Service Layer Pattern**
Encapsulates business logic in service classes, making code maintainable and testable.

### 3. **Mapper Pattern (MapStruct)**
Automates object transformation between layers, reducing boilerplate code.

### 4. **Repository Pattern**
Abstracts data access logic, making the application independent of database implementation.

### 5. **Dependency Injection**
Uses Spring's dependency injection to manage component lifecycles and loose coupling.

## Best Practices Implemented

 **Separation of Concerns** - Each layer has a specific responsibility  
 **API Security** - DTOs control data exposure  
 **Code Generation** - MapStruct eliminates manual mapping  
 **Automatic Schema Management** - JPA DDL-auto creates tables  
 **REST API Standards** - Proper HTTP methods and endpoints  
 **Type Safety** - Strong typing through Java  
 **Dependency Injection** - Spring manages dependencies  
 **Reusable Services** - Business logic in services layer  

## Troubleshooting

### Issue: Database Connection Failed
**Solution:**
- Ensure MySQL is running on port 3307
- Check username/password in `application.properties`
- Verify the database URL format

### Issue: Port Already in Use
**Solution:**
- Change `server.port` in `application.properties` to an available port
- Or kill the process using port 8077

### Issue: MapStruct Mapping Not Generated
**Solution:**
- Run `mvn clean install` to regenerate mappers
- Check compiler output in `target/generated-sources/annotations/`

## Contributing

When contributing to this project:
1. Follow the established layered architecture
2. Always create DTOs for API responses
3. Use MapStruct for entity-DTO conversions
4. Maintain service layer for business logic
5. Write meaningful commit messages

## License

This project is provided as educational material for learning Spring Boot and DTO patterns.

## Support

For questions or issues:
1. Check the troubleshooting section
2. Review the application logs
3. Verify database configuration
4. Ensure Java 17 is being used

---

**Version:** 0.0.1-SNAPSHOT  
**Java Version:** 17  
**Spring Boot Version:** 3.5.3  
**Last Updated:** 2024

