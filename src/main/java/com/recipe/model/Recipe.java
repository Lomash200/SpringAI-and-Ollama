package com.recipe.model;

import java.util.List;

/**
 * CONCEPT: Output Parser / Structured Output
 *
 * Spring AI can automatically convert AI responses into Java objects.
 * When you call .entity(Recipe.class), Spring AI:
 *   1. Tells the AI model to respond in JSON format
 *   2. Parses the JSON response into this Java record automatically
 *   3. No manual JSON parsing needed!
 *
 * Java Records (Java 16+) are perfect for this - immutable data carriers
 * with auto-generated constructors, getters, equals, hashCode, toString.
 */
public record Recipe(
        String name,
        String description,
        String cuisine,
        String difficulty,       // Easy / Medium / Hard
        int prepTimeMinutes,
        int cookTimeMinutes,
        int servings,
        List<String> ingredients,
        List<String> steps,
        String chefTip,          // A bonus tip from the AI chef
        List<String> tags        // e.g. ["vegetarian", "gluten-free"]
) {}
