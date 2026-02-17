import React from 'react';
import RecipeCard from './RecipeCard';
import '../styles/RecipeList.css';

/**
 * RecipeList Component
 * 
 * Displays a list of recipes or a message when no recipes are found
 * 
 * @param {Array} recipes - Array of recipe objects
 * @param {boolean} isLoading - Loading state
 * @param {boolean} hasSearched - Whether user has performed a search
 */
const RecipeList = ({ recipes, isLoading, hasSearched }) => {
  if (isLoading) {
    return (
      <div className="recipe-list-container">
        <div className="loading-container">
          <div className="loading-spinner"></div>
          <p className="loading-text">Finding delicious recipes...</p>
        </div>
      </div>
    );
  }

  if (!hasSearched) {
    return (
      <div className="recipe-list-container">
        <div className="welcome-message">
          <h2>🍽️ Welcome to Tasty Tracks!</h2>
          <p>Enter the ingredients you have at home to find amazing recipes.</p>
          <div className="example-searches">
            <h3>Try these ingredient combinations:</h3>
            <ul>
              <li>🍅 tomato, onion, egg</li>
              <li>🍗 chicken, rice, carrot</li>
              <li>🥖 bread, cheese, butter</li>
              <li>🍝 pasta, tomato, garlic</li>
            </ul>
          </div>
        </div>
      </div>
    );
  }

  if (recipes.length === 0) {
    return (
      <div className="recipe-list-container">
        <div className="no-results">
          <h2>😕 No Recipes Found</h2>
          <p>We couldn't find any recipes matching your ingredients.</p>
          <p className="suggestion">Try adding more common ingredients or fewer specific ones.</p>
        </div>
      </div>
    );
  }

  return (
    <div className="recipe-list-container">
      <div className="results-header">
        <h2>🎉 Found {recipes.length} Recipe{recipes.length !== 1 ? 's' : ''}</h2>
        <p className="results-subtext">
          Sorted by ingredient match percentage
        </p>
      </div>
      <div className="recipe-grid">
        {recipes.map((recipe) => (
          <RecipeCard key={recipe.id} recipe={recipe} />
        ))}
      </div>
    </div>
  );
};

export default RecipeList;
