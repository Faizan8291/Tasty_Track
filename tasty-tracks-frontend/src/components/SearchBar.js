import React, { useState } from 'react';
import '../styles/SearchBar.css';

/**
 * SearchBar Component
 * 
 * Allows users to enter ingredients and search for recipes
 * 
 * @param {Function} onSearch - Callback function when search is triggered
 */
const SearchBar = ({ onSearch }) => {
  const [ingredientInput, setIngredientInput] = useState('');

  /**
   * Handle form submission
   */
  const handleSubmit = (e) => {
    e.preventDefault();
    
    if (!ingredientInput.trim()) {
      alert('Please enter at least one ingredient');
      return;
    }

    // Split comma-separated ingredients and clean them
    const ingredients = ingredientInput
      .split(',')
      .map(item => item.trim())
      .filter(item => item.length > 0);

    if (ingredients.length === 0) {
      alert('Please enter valid ingredients');
      return;
    }

    onSearch(ingredients);
  };

  /**
   * Handle input change
   */
  const handleInputChange = (e) => {
    setIngredientInput(e.target.value);
  };

  /**
   * Clear input field
   */
  const handleClear = () => {
    setIngredientInput('');
  };

  return (
    <div className="search-bar-container">
      <form onSubmit={handleSubmit} className="search-form">
        <div className="input-wrapper">
          <input
            type="text"
            value={ingredientInput}
            onChange={handleInputChange}
            placeholder="Enter ingredients (e.g., tomato, onion, egg)"
            className="ingredient-input"
          />
          {ingredientInput && (
            <button
              type="button"
              onClick={handleClear}
              className="clear-button"
              aria-label="Clear input"
            >
              ✕
            </button>
          )}
        </div>
        <button type="submit" className="search-button">
          🔍 Find Recipes
        </button>
      </form>
      <p className="search-hint">
        💡 Tip: Separate ingredients with commas
      </p>
    </div>
  );
};

export default SearchBar;
