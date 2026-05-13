package com.recipe.model;

import java.util.List;

/**
 * CONCEPT: Request Model
 *
 * This record captures what the user wants.
 * It comes in as JSON from the frontend via @RequestBody.
 *
 * Example JSON body:
 * {
 *   "ingredients": ["chicken", "garlic", "lemon"],
 *   "cuisine": "Italian",
 *   "dietary": "none",
 *   "servings": 4
 * }
 */
public record RecipeRequest(
        List<String> ingredients,  // What ingredients the user has
        String cuisine,            // Preferred cuisine style (optional)
        String dietary,            // Dietary restrictions (vegetarian, vegan, etc.)
        int servings               // How many people to cook for
) {}
