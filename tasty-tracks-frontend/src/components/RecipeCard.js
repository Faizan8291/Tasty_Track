import React from 'react';
import '../styles/RecipeCard.css';

/**
 * RecipeCard Component
 * 
 * Displays a single recipe in a card format with all details
 * 
 * @param {Object} recipe - Recipe object with name, description, ingredients, instructions
 */
const RecipeCard = ({ recipe }) => {
  return (
    <div className="recipe-card">
      <div className="recipe-header">
        <h2 className="recipe-name">{recipe.name}</h2>
        {recipe.matchPercentage && (
          <span className="match-badge">
            {Math.round(recipe.matchPercentage)}% Match
          </span>
        )}
      </div>
      
      <p className="recipe-description">{recipe.description}</p>
      
      <div className="recipe-section">
        <h3 className="section-title">🥘 Ingredients</h3>
        <ul className="ingredients-list">
          {recipe.ingredients && recipe.ingredients.map((ingredient, index) => (
            <li key={index} className="ingredient-item">
              {ingredient}
            </li>
          ))}
        </ul>
      </div>
      
      <div className="recipe-section">
        <h3 className="section-title">📝 Instructions</h3>
        <div className="instructions">
          {recipe.instructions && recipe.instructions.split('\n').map((step, index) => (
            <p key={index} className="instruction-step">
              {step}
            </p>
          ))}
        </div>
      </div>
    </div>
  );
};

export default RecipeCard;
