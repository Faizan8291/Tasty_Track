import React, { useState } from 'react';
import SearchBar from './components/SearchBar';
import RecipeList from './components/RecipeList';
import recipeService from './services/recipeService';
import './styles/App.css';

/**
 * Main App Component
 * 
 * Root component that manages the application state and coordinates
 * between SearchBar and RecipeList components
 */
function App() {
  const [recipes, setRecipes] = useState([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState(null);
  const [hasSearched, setHasSearched] = useState(false);
  const [searchedIngredients, setSearchedIngredients] = useState([]);

  /**
   * Handle recipe search
   * 
   * @param {Array<string>} ingredients - Array of ingredient names
   */
  const handleSearch = async (ingredients) => {
    setIsLoading(true);
    setError(null);
    setHasSearched(true);
    setSearchedIngredients(ingredients);

    try {
      const response = await recipeService.searchRecipes(ingredients);
      
      if (response.success) {
        setRecipes(response.data);
        console.log(`Found ${response.data.length} recipes`);
      } else {
        setError(response.message || 'Failed to search recipes');
        setRecipes([]);
      }
    } catch (err) {
      console.error('Error searching recipes:', err);
      
      // Handle different error scenarios
      if (err.response) {
        // Server responded with error
        setError(err.response.data.message || 'Server error occurred');
      } else if (err.request) {
        // Request made but no response
        setError('Cannot connect to server. Please make sure the backend is running on http://localhost:8080');
      } else {
        // Other errors
        setError('An unexpected error occurred');
      }
      
      setRecipes([]);
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="app">
      {/* Header */}
      <header className="app-header">
        <div className="header-content">
          <h1 className="app-title">
            🍽️ Tasty Tracks
          </h1>
          <p className="app-tagline">
            Discover delicious recipes from ingredients you already have
          </p>
        </div>
      </header>

      {/* Main Content */}
      <main className="app-main">
        {/* Search Section */}
        <section className="search-section">
          <SearchBar onSearch={handleSearch} />
          
          {/* Display searched ingredients */}
          {hasSearched && searchedIngredients.length > 0 && (
            <div className="searched-ingredients">
              <p className="searched-label">Searching with:</p>
              <div className="ingredient-tags">
                {searchedIngredients.map((ingredient, index) => (
                  <span key={index} className="ingredient-tag">
                    {ingredient}
                  </span>
                ))}
              </div>
            </div>
          )}
        </section>

        {/* Error Display */}
        {error && (
          <div className="error-container">
            <div className="error-message">
              <span className="error-icon">⚠️</span>
              <p>{error}</p>
            </div>
          </div>
        )}

        {/* Results Section */}
        <section className="results-section">
          <RecipeList 
            recipes={recipes} 
            isLoading={isLoading} 
            hasSearched={hasSearched}
          />
        </section>
      </main>

      {/* Footer */}
      <footer className="app-footer">
        <p>Made with ❤️ by Tasty Tracks Team | © 2024</p>
      </footer>
    </div>
  );
}

export default App;
