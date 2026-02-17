package com.tastytracks.service;

import com.tastytracks.dto.RecipeResponse;
import com.tastytracks.dto.RecipeSearchRequest;
import com.tastytracks.model.Recipe;

import java.util.List;

/**
 * Service interface for Recipe business logic
 */
public interface RecipeService {

    /**
     * Search for recipes based on available ingredients
     * 
     * @param searchRequest Request containing list of available ingredients
     * @return List of matching recipes with match percentages
     */
    List<RecipeResponse> searchRecipesByIngredients(RecipeSearchRequest searchRequest);

    /**
     * Get all recipes
     * 
     * @return List of all recipes
     */
    List<RecipeResponse> getAllRecipes();

    /**
     * Get recipe by ID
     * 
     * @param id Recipe ID
     * @return Recipe response
     */
    RecipeResponse getRecipeById(Long id);

    /**
     * Create a new recipe
     * 
     * @param recipe Recipe to create
     * @return Created recipe
     */
    Recipe createRecipe(Recipe recipe);

    /**
     * Initialize sample recipes in database
     */
    void initializeSampleRecipes();
}
