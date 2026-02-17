package com.tastytracks.dto;

import com.tastytracks.model.Recipe;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.List;

/**
 * Data Transfer Object for recipe responses
 * 
 * Used to send recipe information to the frontend
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeResponse {

    private Long id;
    private String name;
    private String description;
    private List<String> ingredients;
    private String instructions;
    private Double matchPercentage; // Percentage of user ingredients that match

    /**
     * Converts a Recipe entity to RecipeResponse DTO
     * 
     * @param recipe Recipe entity
     * @return RecipeResponse DTO
     */
    public static RecipeResponse fromEntity(Recipe recipe) {
        RecipeResponse response = new RecipeResponse();
        response.setId(recipe.getId());
        response.setName(recipe.getName());
        response.setDescription(recipe.getDescription());
        response.setIngredients(Arrays.asList(recipe.getIngredientsArray()));
        response.setInstructions(recipe.getInstructions());
        return response;
    }

    /**
     * Converts a Recipe entity to RecipeResponse DTO with match percentage
     * 
     * @param recipe Recipe entity
     * @param matchPercentage Match percentage
     * @return RecipeResponse DTO
     */
    public static RecipeResponse fromEntityWithMatch(Recipe recipe, Double matchPercentage) {
        RecipeResponse response = fromEntity(recipe);
        response.setMatchPercentage(matchPercentage);
        return response;
    }
}
