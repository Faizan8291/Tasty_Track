# 🏗️ Tasty Tracks - Architecture Documentation

## System Architecture Overview

Tasty Tracks follows a classic three-tier architecture pattern with clear separation of concerns.

```
┌──────────────────────────────────────────────────────────────┐
│                    PRESENTATION TIER                          │
│                                                                │
│  ┌────────────────────────────────────────────────────────┐  │
│  │              React Frontend (Port 3000)                │  │
│  │                                                        │  │
│  │  Components:                                           │  │
│  │  ├── App.js (Main container)                          │  │
│  │  ├── SearchBar.js (User input)                        │  │
│  │  ├── RecipeList.js (Results display)                  │  │
│  │  └── RecipeCard.js (Individual recipe)                │  │
│  │                                                        │  │
│  │  Services:                                             │  │
│  │  └── recipeService.js (API communication)             │  │
│  │                                                        │  │
│  │  State Management:                                     │  │
│  │  └── React Hooks (useState, useEffect)                │  │
│  └────────────────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────────────────┘
                           │
                           │ HTTP/REST (Axios)
                           │ JSON payloads
                           ▼
┌──────────────────────────────────────────────────────────────┐
│                     APPLICATION TIER                          │
│                                                                │
│  ┌────────────────────────────────────────────────────────┐  │
│  │         Spring Boot Backend (Port 8080)                │  │
│  │                                                        │  │
│  │  ┌──────────────────────────────────────────────────┐ │  │
│  │  │          CONTROLLER LAYER                        │ │  │
│  │  │  RecipeController.java                           │ │  │
│  │  │  - POST /api/recipes/search                      │ │  │
│  │  │  - GET  /api/recipes                             │ │  │
│  │  │  - GET  /api/recipes/{id}                        │ │  │
│  │  │  - GET  /api/recipes/health                      │ │  │
│  │  └──────────────────────────────────────────────────┘ │  │
│  │                        │                               │  │
│  │                        ▼                               │  │
│  │  ┌──────────────────────────────────────────────────┐ │  │
│  │  │           SERVICE LAYER                          │ │  │
│  │  │  RecipeService.java (Interface)                  │ │  │
│  │  │  RecipeServiceImpl.java (Implementation)         │ │  │
│  │  │  - searchRecipesByIngredients()                  │ │  │
│  │  │  - getAllRecipes()                               │ │  │
│  │  │  - getRecipeById()                               │ │  │
│  │  │  - createRecipe()                                │ │  │
│  │  │  - Matching Algorithm (70% threshold)            │ │  │
│  │  └──────────────────────────────────────────────────┘ │  │
│  │                        │                               │  │
│  │                        ▼                               │  │
│  │  ┌──────────────────────────────────────────────────┐ │  │
│  │  │         REPOSITORY LAYER                         │ │  │
│  │  │  RecipeRepository.java                           │ │  │
│  │  │  - extends JpaRepository                         │ │  │
│  │  │  - findAll()                                     │ │  │
│  │  │  - findById()                                    │ │  │
│  │  │  - Custom queries                                │ │  │
│  │  └──────────────────────────────────────────────────┘ │  │
│  │                        │                               │  │
│  │                        ▼                               │  │
│  │  ┌──────────────────────────────────────────────────┐ │  │
│  │  │            MODEL LAYER                           │ │  │
│  │  │  Recipe.java (Entity)                            │ │  │
│  │  │  - @Entity annotation                            │ │  │
│  │  │  - Maps to recipes table                         │ │  │
│  │  └──────────────────────────────────────────────────┘ │  │
│  │                                                        │  │
│  │  Supporting Components:                                │  │
│  │  ├── DTOs (Data Transfer Objects)                     │  │
│  │  ├── Exception Handlers                               │  │
│  │  └── Configuration (CORS, etc.)                       │  │
│  └────────────────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────────────────┘
                           │
                           │ JDBC/JPA
                           │ Hibernate ORM
                           ▼
┌──────────────────────────────────────────────────────────────┐
│                       DATA TIER                               │
│                                                                │
│  ┌────────────────────────────────────────────────────────┐  │
│  │              MySQL Database (Port 3306)                │  │
│  │                                                        │  │
│  │  Database: tasty_tracks_db                            │  │
│  │                                                        │  │
│  │  ┌──────────────────────────────────────────────────┐ │  │
│  │  │              recipes table                       │ │  │
│  │  │  - id (BIGINT, PK, AUTO_INCREMENT)              │ │  │
│  │  │  - name (VARCHAR 200)                           │ │  │
│  │  │  - description (VARCHAR 500)                    │ │  │
│  │  │  - ingredients (TEXT)                           │ │  │
│  │  │  - instructions (TEXT)                          │ │  │
│  │  │  - created_at (TIMESTAMP)                       │ │  │
│  │  │  - updated_at (TIMESTAMP)                       │ │  │
│  │  └──────────────────────────────────────────────────┘ │  │
│  └────────────────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────────────────┘
```

## Component Interactions

### 1. Recipe Search Flow

```
User enters ingredients
        │
        ▼
┌─────────────────┐
│   SearchBar     │ ─── Validates input
│   Component     │ ─── Splits comma-separated values
└─────────────────┘
        │
        ▼
┌─────────────────┐
│ recipeService   │ ─── POST request to backend
│   .search()     │ ─── Sends JSON: {"ingredients": [...]}
└─────────────────┘
        │
        ▼
┌─────────────────┐
│ RecipeController│ ─── @PostMapping("/search")
│  .searchRecipes │ ─── Validates request body
└─────────────────┘
        │
        ▼
┌─────────────────┐
│ RecipeService   │ ─── Fetches all recipes
│  .search...     │ ─── Calculates match percentage
│                 │ ─── Filters (>= 70% match)
│                 │ ─── Sorts by match percentage
└─────────────────┘
        │
        ▼
┌─────────────────┐
│RecipeRepository │ ─── JPA query: findAll()
│  .findAll()     │ ─── Returns List<Recipe>
└─────────────────┘
        │
        ▼
┌─────────────────┐
│ MySQL Database  │ ─── SELECT * FROM recipes
└─────────────────┘
        │
        ▼
Results bubbled back up through layers
        │
        ▼
┌─────────────────┐
│   RecipeList    │ ─── Displays results
│   Component     │ ─── Maps to RecipeCard components
└─────────────────┘
```

### 2. Matching Algorithm

```javascript
For each recipe in database:
  1. Get recipe ingredients array
  2. Convert user ingredients to set
  3. Count matching ingredients
  4. Calculate: (matches / total_recipe_ingredients) * 100
  5. If match >= 70%: Include in results
  6. Sort results by match percentage (descending)
```

**Example:**
```
Recipe: Pasta Carbonara
Required: [pasta, bacon, egg, parmesan, pepper, salt]

User has: [pasta, egg, cheese, salt, pepper]

Match calculation:
- pasta ✓
- bacon ✗
- egg ✓
- parmesan ≈ cheese ✓ (in real implementation, exact match only)
- pepper ✓
- salt ✓

Matches: 5 out of 6 = 83.3%
Result: INCLUDED (>= 70%)
```

## Technology Stack Details

### Frontend Technologies

| Technology | Version | Purpose |
|------------|---------|---------|
| React | 18.2.0 | UI framework |
| React DOM | 18.2.0 | DOM rendering |
| Axios | 1.6.2 | HTTP client |
| CSS3 | - | Styling |
| React Scripts | 5.0.1 | Build tooling |

### Backend Technologies

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17+ | Programming language |
| Spring Boot | 3.2.1 | Application framework |
| Spring Web | 3.2.1 | REST API |
| Spring Data JPA | 3.2.1 | Data access |
| Hibernate | 6.x | ORM |
| MySQL Connector | 8.x | Database driver |
| Lombok | Latest | Code generation |
| Maven | 3.6+ | Build tool |

### Database

| Component | Details |
|-----------|---------|
| RDBMS | MySQL 8.0+ |
| Storage Engine | InnoDB |
| Charset | utf8mb4 |
| Collation | utf8mb4_unicode_ci |

## Design Patterns Used

### 1. MVC (Model-View-Controller)
- **Model:** Recipe entity
- **View:** React components
- **Controller:** RecipeController

### 2. Repository Pattern
- Abstracts data access logic
- RecipeRepository interface

### 3. Service Layer Pattern
- Business logic separation
- RecipeService interface and implementation

### 4. DTO (Data Transfer Object)
- Decouples internal models from API responses
- RecipeResponse, RecipeSearchRequest, ApiResponse

### 5. Dependency Injection
- Spring's @Autowired / Constructor injection
- Promotes loose coupling

### 6. Exception Handling Pattern
- Global exception handler
- Standardized error responses

## Data Flow

### Request Flow (Client → Server)

```
1. User Action (Browser)
   └─→ React Component (SearchBar)
       └─→ Event Handler (handleSearch)
           └─→ API Service (recipeService.searchRecipes)
               └─→ Axios HTTP POST
                   └─→ Spring Boot Controller
                       └─→ Service Layer
                           └─→ Repository Layer
                               └─→ Database Query
```

### Response Flow (Server → Client)

```
1. Database Query Result
   └─→ Repository returns List<Recipe>
       └─→ Service processes (filters, sorts)
           └─→ Service returns List<RecipeResponse>
               └─→ Controller wraps in ApiResponse
                   └─→ JSON serialization
                       └─→ HTTP Response
                           └─→ Axios receives response
                               └─→ React updates state
                                   └─→ Component re-renders
                                       └─→ UI updates
```

## Security Considerations

### Current Implementation

1. **CORS Configuration**
   - Allows localhost:3000, 3001
   - Configured in CorsConfig.java

2. **Input Validation**
   - @Valid annotation
   - Bean Validation (JSR-303)

3. **SQL Injection Protection**
   - JPA/Hibernate parameterized queries
   - No raw SQL concatenation

4. **Error Handling**
   - Global exception handler
   - No sensitive information in errors

### Future Enhancements

1. **Authentication & Authorization**
   - Spring Security
   - JWT tokens
   - User roles (USER, ADMIN)

2. **Rate Limiting**
   - Prevent abuse
   - API throttling

3. **HTTPS**
   - SSL/TLS encryption
   - Secure communication

4. **Input Sanitization**
   - XSS prevention
   - Additional validation rules

## Scalability Considerations

### Current Architecture

- **Single server deployment**
- **Direct database connection**
- **Synchronous processing**

### Future Scalability Options

1. **Horizontal Scaling**
   - Multiple backend instances
   - Load balancer (Nginx, AWS ELB)
   - Session management (Redis)

2. **Database Optimization**
   - Connection pooling (HikariCP - already included)
   - Read replicas
   - Caching layer (Redis, Memcached)

3. **Microservices**
   - Recipe Service
   - User Service
   - Search Service
   - API Gateway

4. **Cloud Deployment**
   - AWS (EC2, RDS, S3)
   - Docker containers
   - Kubernetes orchestration

## Performance Metrics

### Expected Performance

| Metric | Target | Notes |
|--------|--------|-------|
| API Response Time | < 200ms | For search endpoint |
| Database Query | < 50ms | Simple queries |
| Frontend Load Time | < 2s | Initial load |
| Concurrent Users | 100+ | Small-scale deployment |

### Optimization Techniques

1. **Database Indexing**
   - Index on recipe name
   - Potential full-text search index

2. **Caching**
   - Frontend: Browser cache
   - Backend: Application cache
   - Database: Query cache

3. **Lazy Loading**
   - Load recipes on demand
   - Pagination for large result sets

4. **Code Splitting**
   - React lazy loading
   - Smaller bundle sizes

## Deployment Architecture

### Development Environment

```
Developer Machine
├── Frontend: npm start (Port 3000)
├── Backend: mvn spring-boot:run (Port 8080)
└── Database: MySQL (Port 3306)
```

### Production Environment (Proposed)

```
┌─────────────────────────────────────┐
│         Load Balancer (Nginx)       │
└─────────────────────────────────────┘
           │
    ┌──────┴──────┐
    ▼             ▼
┌─────────┐   ┌─────────┐
│ Frontend│   │ Frontend│   (Static files - CDN/S3)
│ Server 1│   │ Server 2│
└─────────┘   └─────────┘
    │             │
    └──────┬──────┘
           ▼
┌─────────────────────────────────────┐
│    API Load Balancer                │
└─────────────────────────────────────┘
           │
    ┌──────┴──────┐
    ▼             ▼
┌─────────┐   ┌─────────┐
│ Backend │   │ Backend │   (Spring Boot instances)
│ Server 1│   │ Server 2│
└─────────┘   └─────────┘
    │             │
    └──────┬──────┘
           ▼
┌─────────────────────────────────────┐
│      Database Cluster               │
│  ┌─────────┐    ┌──────────┐      │
│  │ Primary │───→│ Read     │      │
│  │ MySQL   │    │ Replicas │      │
│  └─────────┘    └──────────┘      │
└─────────────────────────────────────┘
```

## Monitoring & Logging

### Logging Strategy

```
Frontend:
└── Console logging (development)
└── Error tracking service (production)

Backend:
├── SLF4J + Logback
├── Log levels: DEBUG, INFO, WARN, ERROR
└── Log aggregation (future: ELK stack)

Database:
└── Slow query log
└── Error log
```

### Metrics to Monitor

1. **Application Metrics**
   - Request count
   - Response times
   - Error rates
   - Active users

2. **System Metrics**
   - CPU usage
   - Memory usage
   - Disk I/O
   - Network traffic

3. **Database Metrics**
   - Query performance
   - Connection pool usage
   - Lock waits
   - Replication lag

---

This architecture provides a solid foundation for a production-ready application while remaining simple enough for educational purposes and future enhancements.
