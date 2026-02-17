# 📡 Tasty Tracks - API Examples & Testing Guide

Complete guide for testing the Tasty Tracks API with various tools.

## Base URL

```
http://localhost:8080/api/recipes
```

---

## 1. Search Recipes by Ingredients

### Endpoint Details
- **Method:** POST
- **Path:** `/search`
- **Content-Type:** application/json

### Request Examples

#### Example 1: Breakfast Ingredients

**Request:**
```json
POST http://localhost:8080/api/recipes/search
Content-Type: application/json

{
  "ingredients": ["egg", "bread", "butter", "milk"]
}
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Found 2 matching recipe(s)",
  "data": [
    {
      "id": 2,
      "name": "Scrambled Eggs with Toast",
      "description": "Quick and easy breakfast",
      "ingredients": ["egg", "bread", "butter", "milk", "salt", "pepper"],
      "instructions": "1. Beat eggs with milk, salt, and pepper\n2. Melt butter in a pan over medium heat\n3. Pour in egg mixture and gently scramble\n4. Toast bread until golden\n5. Serve eggs on toast",
      "matchPercentage": 100.0
    },
    {
      "id": 5,
      "name": "Cheese Omelette",
      "description": "Fluffy omelette with melted cheese",
      "ingredients": ["egg", "cheese", "butter", "milk", "salt", "pepper"],
      "matchPercentage": 83.33
    }
  ]
}
```

#### Example 2: Asian Cuisine

**Request:**
```json
{
  "ingredients": ["rice", "egg", "soy sauce", "carrot", "peas"]
}
```

**Response:**
```json
{
  "success": true,
  "message": "Found 1 matching recipe(s)",
  "data": [
    {
      "id": 7,
      "name": "Fried Rice",
      "description": "Asian-inspired fried rice with vegetables",
      "ingredients": ["rice", "egg", "carrot", "peas", "onion", "soy sauce", "garlic", "oil"],
      "instructions": "...",
      "matchPercentage": 87.5
    }
  ]
}
```

#### Example 3: No Matches

**Request:**
```json
{
  "ingredients": ["caviar", "truffles", "gold flakes"]
}
```

**Response:**
```json
{
  "success": true,
  "message": "No recipes found matching your ingredients",
  "data": []
}
```

#### Example 4: Validation Error

**Request:**
```json
{
  "ingredients": []
}
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2024-02-16T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "ingredients": "Ingredients list cannot be empty"
  },
  "path": "/api/recipes/search"
}
```

---

## 2. Get All Recipes

### Endpoint Details
- **Method:** GET
- **Path:** `/`

### Request Example

**Request:**
```
GET http://localhost:8080/api/recipes
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Retrieved 12 recipe(s)",
  "data": [
    {
      "id": 1,
      "name": "Classic Tomato Pasta",
      "description": "Simple and delicious pasta with fresh tomato sauce",
      "ingredients": ["pasta", "tomato", "garlic", "olive oil", "basil", "salt", "pepper"],
      "instructions": "...",
      "matchPercentage": null
    },
    // ... more recipes
  ]
}
```

---

## 3. Get Recipe by ID

### Endpoint Details
- **Method:** GET
- **Path:** `/{id}`

### Request Examples

#### Example 1: Valid ID

**Request:**
```
GET http://localhost:8080/api/recipes/1
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Recipe retrieved successfully",
  "data": {
    "id": 1,
    "name": "Classic Tomato Pasta",
    "description": "Simple and delicious pasta with fresh tomato sauce",
    "ingredients": ["pasta", "tomato", "garlic", "olive oil", "basil", "salt", "pepper"],
    "instructions": "1. Boil pasta according to package instructions\n2. Heat olive oil in a pan and sauté minced garlic\n3. Add chopped tomatoes and cook for 10 minutes\n4. Season with salt and pepper\n5. Toss pasta with sauce\n6. Garnish with fresh basil",
    "matchPercentage": null
  }
}
```

#### Example 2: Invalid ID

**Request:**
```
GET http://localhost:8080/api/recipes/999
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2024-02-16T10:35:00",
  "status": 404,
  "error": "Not Found",
  "message": "Recipe not found with id: 999",
  "path": "/api/recipes/999"
}
```

---

## 4. Health Check

### Endpoint Details
- **Method:** GET
- **Path:** `/health`

### Request Example

**Request:**
```
GET http://localhost:8080/api/recipes/health
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Tasty Tracks API is running!",
  "data": "OK"
}
```

---

## Testing Tools

### 1. cURL Commands

#### Search Recipes
```bash
curl -X POST http://localhost:8080/api/recipes/search \
  -H "Content-Type: application/json" \
  -d '{
    "ingredients": ["tomato", "onion", "egg"]
  }'
```

#### Get All Recipes
```bash
curl http://localhost:8080/api/recipes
```

#### Get Recipe by ID
```bash
curl http://localhost:8080/api/recipes/1
```

#### Health Check
```bash
curl http://localhost:8080/api/recipes/health
```

### 2. Postman Collection

Create a new collection in Postman with these requests:

**Request 1: Search Recipes**
```
Method: POST
URL: http://localhost:8080/api/recipes/search
Headers: Content-Type: application/json
Body (raw JSON):
{
  "ingredients": ["tomato", "onion", "egg"]
}
```

**Request 2: Get All Recipes**
```
Method: GET
URL: http://localhost:8080/api/recipes
```

**Request 3: Get Recipe by ID**
```
Method: GET
URL: http://localhost:8080/api/recipes/1
```

**Request 4: Health Check**
```
Method: GET
URL: http://localhost:8080/api/recipes/health
```

### 3. HTTPie Commands

```bash
# Search recipes
http POST http://localhost:8080/api/recipes/search \
  ingredients:='["tomato", "onion", "egg"]'

# Get all recipes
http GET http://localhost:8080/api/recipes

# Get recipe by ID
http GET http://localhost:8080/api/recipes/1

# Health check
http GET http://localhost:8080/api/recipes/health
```

### 4. JavaScript (Axios)

```javascript
const axios = require('axios');

// Search recipes
axios.post('http://localhost:8080/api/recipes/search', {
  ingredients: ['tomato', 'onion', 'egg']
})
.then(response => console.log(response.data))
.catch(error => console.error(error));

// Get all recipes
axios.get('http://localhost:8080/api/recipes')
.then(response => console.log(response.data))
.catch(error => console.error(error));
```

### 5. Python (requests)

```python
import requests

# Search recipes
response = requests.post(
    'http://localhost:8080/api/recipes/search',
    json={'ingredients': ['tomato', 'onion', 'egg']}
)
print(response.json())

# Get all recipes
response = requests.get('http://localhost:8080/api/recipes')
print(response.json())
```

---

## Testing Scenarios

### Scenario 1: Perfect Match
**Ingredients:** egg, bread, butter, milk, salt, pepper
**Expected:** Scrambled Eggs with Toast (100% match)

### Scenario 2: Partial Match
**Ingredients:** tomato, pasta
**Expected:** Classic Tomato Pasta (28% match - below threshold, might not appear)

### Scenario 3: Multiple Matches
**Ingredients:** egg, cheese, butter, milk
**Expected:** Multiple recipes with varying match percentages

### Scenario 4: Common Ingredients
**Ingredients:** salt, pepper
**Expected:** Many recipes (most contain these)

### Scenario 5: Specific Cuisine
**Ingredients:** rice, soy sauce, egg, carrot
**Expected:** Fried Rice, possibly Vegetable Stir Fry

---

## Error Scenarios

### 1. Empty Ingredients List
```json
{
  "ingredients": []
}
```
**Expected:** 400 Bad Request - Validation error

### 2. Missing Ingredients Field
```json
{}
```
**Expected:** 400 Bad Request - Validation error

### 3. Invalid JSON
```
{ ingredients: ['egg'] }  // Missing quotes
```
**Expected:** 400 Bad Request - Malformed JSON

### 4. Invalid Recipe ID
```
GET /api/recipes/999
```
**Expected:** 404 Not Found

### 5. Wrong HTTP Method
```
GET /api/recipes/search  // Should be POST
```
**Expected:** 405 Method Not Allowed

---

## Response Status Codes

| Code | Meaning | When It Occurs |
|------|---------|----------------|
| 200 | OK | Successful request |
| 400 | Bad Request | Validation error, invalid input |
| 404 | Not Found | Recipe not found |
| 405 | Method Not Allowed | Wrong HTTP method |
| 500 | Internal Server Error | Server-side error |

---

## Performance Tips

1. **Batch Requests**: If you need multiple recipes, use search instead of getting one by one
2. **Caching**: Frontend caches results to reduce API calls
3. **Pagination**: For future versions, implement pagination for large result sets

---

## Security Notes

1. **CORS**: Currently allows localhost:3000 - update for production
2. **Rate Limiting**: Not implemented - consider for production
3. **Input Validation**: Server validates all inputs
4. **SQL Injection**: Protected by JPA/Hibernate parameterized queries

---

**Happy Testing! 🧪**
