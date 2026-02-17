package com.tastytracks.controller;

import com.tastytracks.dto.ApiResponse;
import com.tastytracks.dto.RecipeResponse;
import com.tastytracks.dto.RecipeSearchRequest;
import com.tastytracks.service.RecipeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Recipe operations
 * 
 * Provides endpoints for searching recipes, getting all recipes, and managing recipes
 */
@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class RecipeController {

    private final RecipeService recipeService;

    /**
     * Search for recipes based on available ingredients
     * 
     * POST /api/recipes/search
     * 
     * Request Body:
     * {
     *   "ingredients": ["tomato", "onion", "egg"]
     * }
     * 
     * Response:
     * {
     *   "success": true,
     *   "message": "Found 5 matching recipes",
     *   "data": [...]
     * }
     * 
     * @param searchRequest Contains list of available ingredients
     * @return ResponseEntity with list of matching recipes
     */
    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<RecipeResponse>>> searchRecipes(
            @Valid @RequestBody RecipeSearchRequest searchRequest) {
        log.info("Received search request with ingredients: {}", searchRequest.getIngredients());
        
        List<RecipeResponse> recipes = recipeService.searchRecipesByIngredients(searchRequest);
        
        String message = recipes.isEmpty() 
                ? "No recipes found matching your ingredients" 
                : String.format("Found %d matching recipe(s)", recipes.size());
        
        return ResponseEntity.ok(ApiResponse.success(message, recipes));
    }

    /**
     * Get all recipes
     * 
     * GET /api/recipes
     * 
     * @return ResponseEntity with list of all recipes
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<RecipeResponse>>> getAllRecipes() {
        log.info("Fetching all recipes");
        
        List<RecipeResponse> recipes = recipeService.getAllRecipes();
        
        return ResponseEntity.ok(
                ApiResponse.success(
                        String.format("Retrieved %d recipe(s)", recipes.size()), 
                        recipes
                )
        );
    }

    /**
     * Get recipe by ID
     * 
     * GET /api/recipes/{id}
     * 
     * @param id Recipe ID
     * @return ResponseEntity with recipe details
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RecipeResponse>> getRecipeById(@PathVariable Long id) {
        log.info("Fetching recipe with id: {}", id);
        
        RecipeResponse recipe = recipeService.getRecipeById(id);
        
        return ResponseEntity.ok(
                ApiResponse.success("Recipe retrieved successfully", recipe)
        );
    }

    /**
     * Health check endpoint
     * 
     * GET /api/recipes/health
     * 
     * @return Simple health check response
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> healthCheck() {
        return ResponseEntity.ok(
                ApiResponse.success("Tasty Tracks API is running!", "OK")
        );
    }
}
