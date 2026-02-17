package com.tastytracks.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Data Transfer Object for recipe search requests
 * 
 * Contains the list of ingredients the user has available
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeSearchRequest {

    /**
     * List of ingredients available to the user
     * Example: ["tomato", "onion", "egg"]
     */
    @NotEmpty(message = "Ingredients list cannot be empty")
    private List<String> ingredients;
}
