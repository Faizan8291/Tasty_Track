# 🍽️ Tasty Tracks - Recipe Suggestion Web Application

A full-stack web application that helps users discover delicious recipes based on ingredients they have at home.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [API Documentation](#api-documentation)
- [Usage Examples](#usage-examples)
- [Future Improvements](#future-improvements)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

Tasty Tracks is a recipe suggestion application that solves a common problem: "What can I cook with what I have?" Users simply enter the ingredients available at home, and the system intelligently matches them with recipes, showing a match percentage based on how many required ingredients are available.

## ✨ Features

- **Intelligent Recipe Matching**: Search recipes by ingredients with smart matching algorithm
- **Match Percentage**: See how well your ingredients match each recipe (70%+ threshold)
- **Beautiful UI**: Clean, modern, and responsive design
- **Real-time Search**: Fast and efficient ingredient-based search
- **Comprehensive Recipe Details**: View ingredients, instructions, and descriptions
- **Mobile-Friendly**: Fully responsive design works on all devices
- **Error Handling**: Robust error handling with user-friendly messages
- **Pre-loaded Recipes**: Comes with 12 sample recipes to get started

## 🛠️ Tech Stack

### Backend
- **Java 17+**
- **Spring Boot 3.2.1**
- **Spring Web** - RESTful API
- **Spring Data JPA** - Database operations
- **MySQL** - Database
- **Lombok** - Reduce boilerplate code
- **Maven** - Dependency management

### Frontend
- **React 18.2.0** - UI library
- **Axios** - HTTP client
- **CSS3** - Styling
- **Functional Components** - Modern React patterns
- **React Hooks** - State management

## 🏛️ Architecture

The application follows a clean layered architecture:

```
┌─────────────────────────────────────┐
│         Frontend (React)            │
│  ┌─────────────────────────────┐   │
│  │  Components (UI Layer)      │   │
│  │  - SearchBar                │   │
│  │  - RecipeList               │   │
│  │  - RecipeCard               │   │
│  └─────────────────────────────┘   │
│  ┌─────────────────────────────┐   │
│  │  Services (API Layer)       │   │
│  │  - recipeService.js         │   │
│  └─────────────────────────────┘   │
└─────────────────────────────────────┘
                 │ HTTP/REST
                 ▼
┌─────────────────────────────────────┐
│      Backend (Spring Boot)          │
│  ┌─────────────────────────────┐   │
│  │  Controller Layer           │   │
│  │  - RecipeController         │   │
│  └─────────────────────────────┘   │
│  ┌─────────────────────────────┐   │
│  │  Service Layer              │   │
│  │  - RecipeService            │   │
│  │  - Business Logic           │   │
│  └─────────────────────────────┘   │
│  ┌─────────────────────────────┐   │
│  │  Repository Layer           │   │
│  │  - RecipeRepository         │   │
│  └─────────────────────────────┘   │
│  ┌─────────────────────────────┐   │
│  │  Model Layer                │   │
│  │  - Recipe Entity            │   │
│  └─────────────────────────────┘   │
└─────────────────────────────────────┘
                 │ JPA/Hibernate
                 ▼
┌─────────────────────────────────────┐
│         MySQL Database              │
│  ┌─────────────────────────────┐   │
│  │  recipes table              │   │
│  └─────────────────────────────┘   │
└─────────────────────────────────────┘
```

## 📁 Project Structure

```
tasty-tracks/
│
├── tasty-tracks-backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/tastytracks/
│   │   │   │   ├── controller/
│   │   │   │   │   └── RecipeController.java
│   │   │   │   ├── service/
│   │   │   │   │   ├── RecipeService.java
│   │   │   │   │   └── RecipeServiceImpl.java
│   │   │   │   ├── repository/
│   │   │   │   │   └── RecipeRepository.java
│   │   │   │   ├── model/
│   │   │   │   │   └── Recipe.java
│   │   │   │   ├── dto/
│   │   │   │   │   ├── RecipeSearchRequest.java
│   │   │   │   │   ├── RecipeResponse.java
│   │   │   │   │   └── ApiResponse.java
│   │   │   │   ├── exception/
│   │   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   │   └── ErrorResponse.java
│   │   │   │   ├── config/
│   │   │   │   │   └── CorsConfig.java
│   │   │   │   └── TastyTracksApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   └── database-setup.sql
│
└── tasty-tracks-frontend/
    ├── public/
    │   └── index.html
    ├── src/
    │   ├── components/
    │   │   ├── SearchBar.js
    │   │   ├── RecipeList.js
    │   │   └── RecipeCard.js
    │   ├── services/
    │   │   └── recipeService.js
    │   ├── styles/
    │   │   ├── index.css
    │   │   ├── App.css
    │   │   ├── SearchBar.css
    │   │   ├── RecipeList.css
    │   │   └── RecipeCard.css
    │   ├── App.js
    │   └── index.js
    └── package.json
```

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

1. **Java Development Kit (JDK) 17 or higher**
   - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
   - Verify: `java -version`

2. **Maven 3.6 or higher**
   - Download from [Maven](https://maven.apache.org/download.cgi)
   - Verify: `mvn -version`

3. **MySQL 8.0 or higher**
   - Download from [MySQL](https://dev.mysql.com/downloads/mysql/)
   - Verify: `mysql --version`

4. **Node.js 16+ and npm**
   - Download from [Node.js](https://nodejs.org/)
   - Verify: `node -v` and `npm -v`

5. **Git** (optional, for version control)
   - Download from [Git](https://git-scm.com/)

## 🚀 Setup Instructions

### Step 1: Database Setup

1. **Start MySQL Server**
   ```bash
   # On Windows (if installed as service)
   net start MySQL80
   
   # On macOS/Linux
   sudo systemctl start mysql
   # OR
   sudo service mysql start
   ```

2. **Create Database and Tables**
   ```bash
   # Login to MySQL
   mysql -u root -p
   
   # Run the setup script
   source /path/to/tasty-tracks-backend/database-setup.sql
   
   # OR manually create the database
   CREATE DATABASE tasty_tracks_db;
   USE tasty_tracks_db;
   # Then copy and paste the CREATE TABLE and INSERT statements
   ```

3. **Verify Database**
   ```sql
   USE tasty_tracks_db;
   SHOW TABLES;
   SELECT COUNT(*) FROM recipes;
   -- Should show 10-12 recipes
   ```

### Step 2: Backend Setup

1. **Navigate to Backend Directory**
   ```bash
   cd tasty-tracks-backend
   ```

2. **Configure Database Connection**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_mysql_password
   ```

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   
   **OR** run the JAR file:
   ```bash
   java -jar target/tasty-tracks-backend-1.0.0.jar
   ```

5. **Verify Backend is Running**
   
   Open browser and go to:
   ```
   http://localhost:8080/api/recipes/health
   ```
   
   You should see:
   ```json
   {
     "success": true,
     "message": "Tasty Tracks API is running!",
     "data": "OK"
   }
   ```

### Step 3: Frontend Setup

1. **Navigate to Frontend Directory**
   ```bash
   cd tasty-tracks-frontend
   ```

2. **Install Dependencies**
   ```bash
   npm install
   ```

3. **Start Development Server**
   ```bash
   npm start
   ```

4. **Access Application**
   
   The application will automatically open in your browser at:
   ```
   http://localhost:3000
   ```

### Step 4: Test the Application

1. **Try a Sample Search**
   
   Enter ingredients in the search box:
   ```
   tomato, onion, egg
   ```
   
   Click "Find Recipes"

2. **Expected Results**
   
   You should see recipes like:
   - Scrambled Eggs with Toast (100% match if you have all ingredients)
   - Classic Tomato Pasta
   - Fried Rice
   - And more...

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/recipes
```

### Endpoints

#### 1. Search Recipes by Ingredients

**Endpoint:** `POST /api/recipes/search`

**Request Body:**
```json
{
  "ingredients": ["tomato", "onion", "egg"]
}
```

**Response:**
```json
{
  "success": true,
  "message": "Found 5 matching recipe(s)",
  "data": [
    {
      "id": 1,
      "name": "Classic Tomato Pasta",
      "description": "Simple and delicious pasta with fresh tomato sauce",
      "ingredients": ["pasta", "tomato", "garlic", "olive oil", "basil", "salt", "pepper"],
      "instructions": "1. Boil pasta...\n2. Heat olive oil...",
      "matchPercentage": 85.7
    }
  ]
}
```

**Status Codes:**
- `200 OK` - Success
- `400 Bad Request` - Invalid input
- `500 Internal Server Error` - Server error

#### 2. Get All Recipes

**Endpoint:** `GET /api/recipes`

**Response:**
```json
{
  "success": true,
  "message": "Retrieved 12 recipe(s)",
  "data": [...]
}
```

#### 3. Get Recipe by ID

**Endpoint:** `GET /api/recipes/{id}`

**Response:**
```json
{
  "success": true,
  "message": "Recipe retrieved successfully",
  "data": {
    "id": 1,
    "name": "Classic Tomato Pasta",
    ...
  }
}
```

**Status Codes:**
- `200 OK` - Recipe found
- `404 Not Found` - Recipe not found

#### 4. Health Check

**Endpoint:** `GET /api/recipes/health`

**Response:**
```json
{
  "success": true,
  "message": "Tasty Tracks API is running!",
  "data": "OK"
}
```

## 💡 Usage Examples

### Example 1: Breakfast Recipes

**Input:**
```
egg, bread, butter, milk
```

**Expected Results:**
- Scrambled Eggs with Toast (100% match)
- Cheese Omelette (83% match)

### Example 2: Vegetarian Meals

**Input:**
```
rice, carrot, onion, broccoli
```

**Expected Results:**
- Vegetable Stir Fry (85% match)
- Fried Rice (75% match)

### Example 3: Quick Snacks

**Input:**
```
bread, cheese, butter
```

**Expected Results:**
- Grilled Cheese Sandwich (100% match)

## 🔮 Future Improvements

### High Priority
1. **User Authentication**
   - User registration and login
   - Save favorite recipes
   - Personal recipe collections

2. **Advanced Search**
   - Filter by cuisine type
   - Dietary restrictions (vegetarian, vegan, gluten-free)
   - Cooking time filter
   - Difficulty level

3. **Recipe Management**
   - Add new recipes via UI
   - Edit existing recipes
   - Delete recipes
   - Upload recipe images

### Medium Priority
4. **Enhanced Matching Algorithm**
   - Partial ingredient matching (e.g., "tomato sauce" matches "tomato")
   - Ingredient substitution suggestions
   - Optional vs required ingredients

5. **Nutrition Information**
   - Calories per serving
   - Macronutrients (protein, carbs, fats)
   - Vitamins and minerals

6. **Social Features**
   - Recipe ratings and reviews
   - Share recipes via social media
   - Community recipe submissions

### Low Priority
7. **Mobile App**
   - Native iOS and Android apps
   - Barcode scanner for ingredients

8. **AI Enhancements**
   - Recipe recommendations based on preferences
   - Meal planning assistant
   - Grocery list generator

9. **Internationalization**
   - Multi-language support
   - Regional recipe variations
   - Unit conversion (metric/imperial)

## 🐛 Troubleshooting

### Backend Issues

**Problem:** Cannot connect to database
```
Solution: 
1. Check MySQL is running
2. Verify credentials in application.properties
3. Ensure database tasty_tracks_db exists
```

**Problem:** Port 8080 already in use
```
Solution:
1. Change port in application.properties:
   server.port=8081
2. Update frontend API URL accordingly
```

### Frontend Issues

**Problem:** CORS error
```
Solution:
1. Verify backend CORS configuration
2. Check backend is running on http://localhost:8080
3. Clear browser cache
```

**Problem:** Cannot connect to backend
```
Solution:
1. Verify backend is running
2. Check API base URL in recipeService.js
3. Test backend health endpoint directly
```

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Code Standards
- Follow Java naming conventions for backend
- Use ESLint for JavaScript code
- Write meaningful commit messages
- Add comments for complex logic
- Include unit tests for new features

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Authors

- **Tasty Tracks Team** - Initial work

## 🙏 Acknowledgments

- Spring Boot documentation
- React documentation
- MySQL documentation
- All contributors and users

## 📞 Support

For support, email support@tastytracks.com or open an issue in the repository.

---

**Happy Cooking! 🍳👨‍🍳👩‍🍳**
