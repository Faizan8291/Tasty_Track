import axios from 'axios';

/**
 * API Service for communicating with Tasty Tracks backend
 * 
 * Base URL points to Spring Boot backend running on port 8080
 */

const API_BASE_URL = 'http://localhost:8080/api/recipes';

/**
 * Axios instance with default configuration
 */
const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: 10000, // 10 second timeout
});

/**
 * Recipe API Service
 */
const recipeService = {
  /**
   * Search for recipes based on ingredients
   * 
   * @param {Array<string>} ingredients - Array of ingredient names
   * @returns {Promise} API response with matching recipes
   */
  searchRecipes: async (ingredients) => {
    try {
      const response = await api.post('/search', { ingredients });
      return response.data;
    } catch (error) {
      console.error('Error searching recipes:', error);
      throw error;
    }
  },

  /**
   * Get all recipes
   * 
   * @returns {Promise} API response with all recipes
   */
  getAllRecipes: async () => {
    try {
      const response = await api.get('/');
      return response.data;
    } catch (error) {
      console.error('Error fetching all recipes:', error);
      throw error;
    }
  },

  /**
   * Get recipe by ID
   * 
   * @param {number} id - Recipe ID
   * @returns {Promise} API response with recipe details
   */
  getRecipeById: async (id) => {
    try {
      const response = await api.get(`/${id}`);
      return response.data;
    } catch (error) {
      console.error('Error fetching recipe:', error);
      throw error;
    }
  },

  /**
   * Health check
   * 
   * @returns {Promise} API response
   */
  healthCheck: async () => {
    try {
      const response = await api.get('/health');
      return response.data;
    } catch (error) {
      console.error('Error checking health:', error);
      throw error;
    }
  },
};

export default recipeService;
