package com.tastytracks.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Recipe Entity - Represents a recipe in the database
 * 
 * This entity stores recipe information including name, description,
 * ingredients, and cooking instructions.
 */
@Entity
@Table(name = "recipes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 500)
    private String description;

    /**
     * Ingredients stored as comma-separated string
     * Example: "tomato,onion,egg,cheese"
     */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String ingredients;

    /**
     * Cooking instructions
     */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String instructions;

    /**
     * Helper method to get ingredients as array
     * 
     * @return Array of ingredient names
     */
    public String[] getIngredientsArray() {
        if (ingredients == null || ingredients.trim().isEmpty()) {
            return new String[0];
        }
        return ingredients.toLowerCase().split(",");
    }

    /**
     * Helper method to set ingredients from array
     * 
     * @param ingredientsArray Array of ingredient names
     */
    public void setIngredientsFromArray(String[] ingredientsArray) {
        if (ingredientsArray == null || ingredientsArray.length == 0) {
            this.ingredients = "";
            return;
        }
        this.ingredients = String.join(",", ingredientsArray).toLowerCase();
    }
}
