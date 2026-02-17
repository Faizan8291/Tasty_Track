-- ========================================
-- Tasty Tracks Database Setup Script
-- ========================================

-- Create database
CREATE DATABASE IF NOT EXISTS tasty_tracks_db;

-- Use the database
USE tasty_tracks_db;

-- Create recipes table
CREATE TABLE IF NOT EXISTS recipes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description VARCHAR(500),
    ingredients TEXT NOT NULL,
    instructions TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert sample recipes
INSERT INTO recipes (name, description, ingredients, instructions) VALUES
('Classic Tomato Pasta', 'Simple and delicious pasta with fresh tomato sauce', 
 'pasta,tomato,garlic,olive oil,basil,salt,pepper',
 '1. Boil pasta according to package instructions
2. Heat olive oil in a pan and sauté minced garlic
3. Add chopped tomatoes and cook for 10 minutes
4. Season with salt and pepper
5. Toss pasta with sauce
6. Garnish with fresh basil'),

('Scrambled Eggs with Toast', 'Quick and easy breakfast', 
 'egg,bread,butter,milk,salt,pepper',
 '1. Beat eggs with milk, salt, and pepper
2. Melt butter in a pan over medium heat
3. Pour in egg mixture and gently scramble
4. Toast bread until golden
5. Serve eggs on toast'),

('Vegetable Stir Fry', 'Healthy and colorful vegetable medley', 
 'broccoli,carrot,bell pepper,onion,garlic,soy sauce,rice',
 '1. Cook rice according to package instructions
2. Heat oil in a wok or large pan
3. Add garlic and onion, stir fry for 1 minute
4. Add carrots and broccoli, stir fry for 3-4 minutes
5. Add bell peppers and soy sauce
6. Cook for another 2 minutes
7. Serve over rice'),

('Chicken Caesar Salad', 'Classic salad with grilled chicken', 
 'chicken breast,lettuce,parmesan cheese,croutons,caesar dressing,lemon',
 '1. Grill chicken breast until cooked through
2. Slice chicken into strips
3. Wash and tear lettuce into bite-sized pieces
4. Toss lettuce with Caesar dressing
5. Add sliced chicken, croutons, and parmesan
6. Squeeze fresh lemon juice over top'),

('Cheese Omelette', 'Fluffy omelette with melted cheese', 
 'egg,cheese,butter,milk,salt,pepper',
 '1. Beat eggs with milk, salt, and pepper
2. Melt butter in a non-stick pan
3. Pour in egg mixture
4. As eggs begin to set, add shredded cheese to one half
5. Fold omelette in half
6. Cook until cheese melts'),

('Tomato Soup', 'Comforting homemade tomato soup', 
 'tomato,onion,garlic,vegetable broth,cream,basil,salt,pepper',
 '1. Sauté chopped onion and garlic in oil
2. Add chopped tomatoes and vegetable broth
3. Simmer for 20 minutes
4. Blend until smooth
5. Stir in cream
6. Season with salt, pepper, and fresh basil'),

('Fried Rice', 'Asian-inspired fried rice with vegetables', 
 'rice,egg,carrot,peas,onion,soy sauce,garlic,oil',
 '1. Use day-old cooked rice (or cook and cool fresh rice)
2. Heat oil in a wok
3. Scramble eggs and set aside
4. Stir fry carrots, peas, and onion
5. Add rice and break up clumps
6. Add soy sauce and garlic
7. Mix in scrambled eggs
8. Stir fry for 3-4 minutes'),

('Grilled Cheese Sandwich', 'Classic comfort food', 
 'bread,cheese,butter',
 '1. Butter one side of each bread slice
2. Place cheese between bread slices (buttered sides out)
3. Heat a pan over medium heat
4. Grill sandwich until golden brown on both sides
5. Cheese should be melted and gooey'),

('Pasta Carbonara', 'Creamy Italian pasta with bacon', 
 'pasta,bacon,egg,parmesan cheese,black pepper,salt',
 '1. Cook pasta according to package instructions
2. Fry bacon until crispy, then chop
3. Beat eggs with parmesan cheese
4. Drain pasta (reserve some pasta water)
5. Mix hot pasta with egg mixture quickly
6. Add bacon and pepper
7. Add pasta water if needed for creaminess'),

('Vegetable Curry', 'Flavorful vegetarian curry', 
 'potato,carrot,onion,tomato,curry powder,coconut milk,garlic,ginger,rice',
 '1. Cook rice according to package instructions
2. Sauté onion, garlic, and ginger
3. Add curry powder and cook for 1 minute
4. Add chopped potatoes and carrots
5. Add tomatoes and coconut milk
6. Simmer until vegetables are tender (20-25 minutes)
7. Serve over rice');

-- Verify data
SELECT COUNT(*) as total_recipes FROM recipes;
SELECT * FROM recipes LIMIT 5;

-- ========================================
-- End of script
-- ========================================
