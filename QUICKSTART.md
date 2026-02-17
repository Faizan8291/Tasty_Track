# 🚀 Tasty Tracks - Quick Start Guide

Get up and running in 5 minutes!

## Prerequisites Checklist

- [ ] Java 17+ installed
- [ ] Maven installed
- [ ] MySQL installed and running
- [ ] Node.js 16+ and npm installed

## Quick Setup (5 steps)

### 1️⃣ Database Setup (2 minutes)

```bash
# Login to MySQL
mysql -u root -p

# Create database
CREATE DATABASE tasty_tracks_db;
USE tasty_tracks_db;

# Run the SQL script
source /path/to/tasty-tracks-backend/database-setup.sql;

# Exit MySQL
exit;
```

### 2️⃣ Backend Setup (2 minutes)

```bash
# Navigate to backend
cd tasty-tracks-backend

# Update application.properties with your MySQL password
# Edit: src/main/resources/application.properties
# Change: spring.datasource.password=your_password

# Run the application
mvn spring-boot:run
```

**Verify backend:** Open http://localhost:8080/api/recipes/health

### 3️⃣ Frontend Setup (1 minute)

```bash
# Open NEW terminal
# Navigate to frontend
cd tasty-tracks-frontend

# Install dependencies and start
npm install && npm start
```

**Application opens automatically at:** http://localhost:3000

### 4️⃣ Test the Application

Enter in search box:
```
tomato, onion, egg
```

Click "Find Recipes" - You should see matching recipes!

### 5️⃣ Done! 🎉

You're ready to discover delicious recipes!

---

## Quick Commands Reference

### Backend
```bash
# Start backend
mvn spring-boot:run

# Build JAR
mvn clean package

# Run JAR
java -jar target/tasty-tracks-backend-1.0.0.jar
```

### Frontend
```bash
# Start frontend
npm start

# Build for production
npm run build

# Run tests
npm test
```

### MySQL
```bash
# Start MySQL (Windows)
net start MySQL80

# Start MySQL (macOS/Linux)
sudo service mysql start

# Login to MySQL
mysql -u root -p
```

---

## Troubleshooting Quick Fixes

### Backend won't start?
1. Check MySQL is running
2. Verify database exists: `USE tasty_tracks_db;`
3. Check port 8080 is free

### Frontend can't connect?
1. Ensure backend is running (test health endpoint)
2. Clear browser cache
3. Check console for errors

### Database errors?
1. Verify credentials in application.properties
2. Check database exists
3. Run database-setup.sql again

---

## Example API Test (Using cURL)

```bash
# Search recipes
curl -X POST http://localhost:8080/api/recipes/search \
  -H "Content-Type: application/json" \
  -d '{"ingredients": ["tomato", "onion", "egg"]}'

# Get all recipes
curl http://localhost:8080/api/recipes

# Health check
curl http://localhost:8080/api/recipes/health
```

---

## Project URLs

- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api/recipes
- **Health Check:** http://localhost:8080/api/recipes/health

---

**Need more help?** Check the full README.md for detailed documentation.

Happy Cooking! 🍽️
