package com.tastytracks.service;

import com.tastytracks.dto.RecipeResponse;
import com.tastytracks.dto.RecipeSearchRequest;
import com.tastytracks.exception.ResourceNotFoundException;
import com.tastytracks.model.Recipe;
import com.tastytracks.repository.RecipeRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;

    @PostConstruct
    public void init() {
        if (recipeRepository.count() == 0) {
            log.info("Database is empty. Initializing with sample recipes...");
            initializeSampleRecipes();
        }
    }


    @Override
    @Transactional(readOnly = true)
    public List<RecipeResponse> searchRecipesByIngredients(RecipeSearchRequest searchRequest) {
        log.info("Searching recipes for ingredients: {}", searchRequest.getIngredients());

        // Normalize user ingredients to lowercase
        Set<String> userIngredients = searchRequest.getIngredients().stream()
                .map(String::toLowerCase)
                .map(String::trim)
                .collect(Collectors.toSet());

        // Get all recipes
        List<Recipe> allRecipes = recipeRepository.findAll();

        // Calculate match for each recipe
        List<RecipeResponse> matchingRecipes = allRecipes.stream()
                .map(recipe -> {
                    double matchPercentage = calculateMatchPercentage(recipe, userIngredients);
                    return RecipeResponse.fromEntityWithMatch(recipe, matchPercentage);
                })
                .filter(response -> response.getMatchPercentage() > 0) // 70% threshold
                .sorted(Comparator.comparing(RecipeResponse::getMatchPercentage).reversed())
                .collect(Collectors.toList());

        log.info("Found {} matching recipes", matchingRecipes.size());
        return matchingRecipes;
    }


//    private double calculateMatchPercentage(Recipe recipe, Set<String> userIngredients) {
//        String[] recipeIngredients = recipe.getIngredientsArray();
//
//        if (recipeIngredients.length == 0) {
//            return 0.0;
//        }
//
//        long matchCount = Arrays.stream(recipeIngredients)
//                .map(String::trim)
//                .filter(userIngredients::contains)
//                .count();
//
//        return (matchCount * 100.0) / recipeIngredients.length;
//    }

    private double calculateMatchPercentage(Recipe recipe, Set<String> userIngredients) {
        String[] recipeIngredients = recipe.getIngredientsArray();

        if (userIngredients.isEmpty()) {
            return 0.0;
        }

        Set<String> recipeIngredientSet = Arrays.stream(recipeIngredients)
                .map(String::trim)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());

        long matchCount = userIngredients.stream()
                .filter(recipeIngredientSet::contains)
                .count();

        return (matchCount * 100.0) / userIngredients.size();
    }


    @Override
    @Transactional(readOnly = true)
    public List<RecipeResponse> getAllRecipes() {
        log.info("Fetching all recipes");
        return recipeRepository.findAll().stream()
                .map(RecipeResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RecipeResponse getRecipeById(Long id) {
        log.info("Fetching recipe with id: {}", id);
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recipe not found with id: " + id));
        return RecipeResponse.fromEntity(recipe);
    }

    @Override
    @Transactional
    public Recipe createRecipe(Recipe recipe) {
        log.info("Creating new recipe: {}", recipe.getName());
        return recipeRepository.save(recipe);
    }

    @Override
    @Transactional
    public void initializeSampleRecipes() {
        List<Recipe> sampleRecipes = Arrays.asList(
                createSampleRecipe(
                        "Classic Tomato Pasta",
                        "Simple and delicious pasta with fresh tomato sauce",
                        "pasta,tomato,garlic,olive oil,basil,salt,pepper",
                        "1. Boil pasta according to package instructions\n2. Heat olive oil in a pan and sauté minced garlic\n3. Add chopped tomatoes and cook for 10 minutes\n4. Season with salt and pepper\n5. Toss pasta with sauce\n6. Garnish with fresh basil"
                ),
                createSampleRecipe(
                        "Scrambled Eggs with Toast",
                        "Quick and easy breakfast",
                        "egg,bread,butter,milk,salt,pepper",
                        "1. Beat eggs with milk, salt, and pepper\n2. Melt butter in a pan over medium heat\n3. Pour in egg mixture and gently scramble\n4. Toast bread until golden\n5. Serve eggs on toast"
                ),
                createSampleRecipe(
                        "Vegetable Stir Fry",
                        "Healthy and colorful vegetable medley",
                        "broccoli,carrot,bell pepper,onion,garlic,soy sauce,rice",
                        "1. Cook rice according to package instructions\n2. Heat oil in a wok or large pan\n3. Add garlic and onion, stir fry for 1 minute\n4. Add carrots and broccoli, stir fry for 3-4 minutes\n5. Add bell peppers and soy sauce\n6. Cook for another 2 minutes\n7. Serve over rice"
                ),
                createSampleRecipe(
                        "Chicken Caesar Salad",
                        "Classic salad with grilled chicken",
                        "chicken breast,lettuce,parmesan cheese,croutons,caesar dressing,lemon",
                        "1. Grill chicken breast until cooked through\n2. Slice chicken into strips\n3. Wash and tear lettuce into bite-sized pieces\n4. Toss lettuce with Caesar dressing\n5. Add sliced chicken, croutons, and parmesan\n6. Squeeze fresh lemon juice over top"
                ),
                createSampleRecipe(
                        "Cheese Omelette",
                        "Fluffy omelette with melted cheese",
                        "egg,cheese,butter,milk,salt,pepper",
                        "1. Beat eggs with milk, salt, and pepper\n2. Melt butter in a non-stick pan\n3. Pour in egg mixture\n4. As eggs begin to set, add shredded cheese to one half\n5. Fold omelette in half\n6. Cook until cheese melts"
                ),
                createSampleRecipe(
                        "Tomato Soup",
                        "Comforting homemade tomato soup",
                        "tomato,onion,garlic,vegetable broth,cream,basil,salt,pepper",
                        "1. Sauté chopped onion and garlic in oil\n2. Add chopped tomatoes and vegetable broth\n3. Simmer for 20 minutes\n4. Blend until smooth\n5. Stir in cream\n6. Season with salt, pepper, and fresh basil"
                ),
                createSampleRecipe(
                        "Fried Rice",
                        "Asian-inspired fried rice with vegetables",
                        "rice,egg,carrot,peas,onion,soy sauce,garlic,oil",
                        "1. Use day-old cooked rice (or cook and cool fresh rice)\n2. Heat oil in a wok\n3. Scramble eggs and set aside\n4. Stir fry carrots, peas, and onion\n5. Add rice and break up clumps\n6. Add soy sauce and garlic\n7. Mix in scrambled eggs\n8. Stir fry for 3-4 minutes"
                ),
                createSampleRecipe(
                        "Grilled Cheese Sandwich",
                        "Classic comfort food",
                        "bread,cheese,butter",
                        "1. Butter one side of each bread slice\n2. Place cheese between bread slices (buttered sides out)\n3. Heat a pan over medium heat\n4. Grill sandwich until golden brown on both sides\n5. Cheese should be melted and gooey"
                ),
                createSampleRecipe(
                        "Pasta Carbonara",
                        "Creamy Italian pasta with bacon",
                        "pasta,bacon,egg,parmesan cheese,black pepper,salt",
                        "1. Cook pasta according to package instructions\n2. Fry bacon until crispy, then chop\n3. Beat eggs with parmesan cheese\n4. Drain pasta (reserve some pasta water)\n5. Mix hot pasta with egg mixture quickly\n6. Add bacon and pepper\n7. Add pasta water if needed for creaminess"
                ),
                createSampleRecipe(
                        "Vegetable Curry",
                        "Flavorful vegetarian curry",
                        "potato,carrot,onion,tomato,curry powder,coconut milk,garlic,ginger,rice",
                        "1. Cook rice according to package instructions\n2. Sauté onion, garlic, and ginger\n3. Add curry powder and cook for 1 minute\n4. Add chopped potatoes and carrots\n5. Add tomatoes and coconut milk\n6. Simmer until vegetables are tender (20-25 minutes)\n7. Serve over rice"
                ),
                createSampleRecipe(
                        "Avocado Toast",
                        "Trendy and nutritious breakfast",
                        "bread,avocado,lemon,salt,pepper,olive oil",
                        "1. Toast bread until golden brown\n2. Mash avocado with lemon juice, salt, and pepper\n3. Spread avocado mixture on toast\n4. Drizzle with olive oil\n5. Optional: add red pepper flakes or everything bagel seasoning"
                ),
                createSampleRecipe(
                        "Chicken Noodle Soup",
                        "Comforting homemade soup",
                        "chicken breast,noodles,carrot,celery,onion,garlic,chicken broth,salt,pepper",
                        "1. Boil chicken breast in chicken broth until cooked\n2. Remove chicken and shred\n3. Add chopped carrots, celery, and onion to broth\n4. Simmer until vegetables are tender\n5. Add noodles and cook according to package instructions\n6. Return shredded chicken to pot\n7. Season with salt and pepper"
                )
        );

        recipeRepository.saveAll(sampleRecipes);
        log.info("Initialized {} sample recipes", sampleRecipes.size());
    }

    /**
     * Helper method to create a Recipe object
     */
    private Recipe createSampleRecipe(String name, String description, String ingredients, String instructions) {
        Recipe recipe = new Recipe();
        recipe.setName(name);
        recipe.setDescription(description);
        recipe.setIngredients(ingredients);
        recipe.setInstructions(instructions);
        return recipe;
    }
}
