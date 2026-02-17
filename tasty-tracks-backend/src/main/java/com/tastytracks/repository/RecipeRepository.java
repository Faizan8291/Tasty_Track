package com.tastytracks.repository;

import com.tastytracks.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Recipe entity
 * 
 * Provides database access methods for Recipe operations
 */
@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    /**
     * Find recipes by name containing the search term (case-insensitive)
     * 
     * @param name Search term
     * @return List of matching recipes
     */
    List<Recipe> findByNameContainingIgnoreCase(String name);

    /**
     * Find all recipes (used for ingredient matching in service layer)
     * 
     * @return List of all recipes
     */
    @Override
    List<Recipe> findAll();

    /**
     * Custom query to find recipes containing specific ingredient
     * 
     * @param ingredient Ingredient to search for
     * @return List of recipes containing the ingredient
     */
    @Query("SELECT r FROM Recipe r WHERE LOWER(r.ingredients) LIKE LOWER(CONCAT('%', :ingredient, '%'))")
    List<Recipe> findByIngredientContaining(@Param("ingredient") String ingredient);
}
