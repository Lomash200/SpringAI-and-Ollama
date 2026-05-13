package com.recipe.controller;

import com.recipe.model.Recipe;
import com.recipe.model.RecipeRequest;
import com.recipe.service.RecipeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

/**
 * CONCEPT: REST Controller
 *
 * This exposes 3 endpoints - each demonstrating a different Spring AI feature:
 *
 *   POST /api/recipe/generate  → Structured Output (returns a Recipe object)
 *   GET  /api/recipe/stream    → Streaming (Server-Sent Events)
 *   GET  /api/recipe/ask       → Simple Q&A chat
 */
@RestController
@RequestMapping("/api/recipe")
@CrossOrigin(origins = "*")  // Allow frontend to call the API
public class RecipeController {

    private static final Logger log = LoggerFactory.getLogger(RecipeController.class);

    // Spring injects RecipeService automatically (@Service + constructor injection)
    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    // =========================================================
    //  ENDPOINT 1: Generate a structured Recipe
    //  POST http://localhost:8080/api/recipe/generate
    //
    //  Body: {
    //    "ingredients": ["chicken", "garlic", "lemon"],
    //    "cuisine": "Italian",
    //    "dietary": "none",
    //    "servings": 4
    //  }
    // =========================================================
    @PostMapping("/generate")
    public ResponseEntity<Recipe> generateRecipe(@RequestBody RecipeRequest request) {
        log.info("Generating recipe with ingredients: {}", request.ingredients());

        try {
            Recipe recipe = recipeService.generateRecipe(request);
            return ResponseEntity.ok(recipe);
        } catch (Exception e) {
            log.error("Failed to generate recipe", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    // =========================================================
    //  ENDPOINT 2: Stream recipe suggestions
    //  GET http://localhost:8080/api/recipe/stream?ingredients=pasta,tomato
    //
    //  Returns: text/event-stream (Server-Sent Events)
    //  The browser receives tokens as they stream in - live!
    // =========================================================
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamRecipe(@RequestParam String ingredients) {
        log.info("Streaming recipe suggestions for: {}", ingredients);
        return recipeService.streamRecipeSuggestion(ingredients);
    }

    // =========================================================
    //  ENDPOINT 3: Ask Chef AI a cooking question
    //  GET http://localhost:8080/api/recipe/ask?q=How do I make pasta al dente?
    // =========================================================
    @GetMapping("/ask")
    public ResponseEntity<String> askChef(@RequestParam String q) {
        log.info("Chef question: {}", q);

        try {
            String answer = recipeService.askChef(q);
            return ResponseEntity.ok(answer);
        } catch (Exception e) {
            log.error("Failed to answer question", e);
            return ResponseEntity.internalServerError().body("Sorry, Chef AI is unavailable.");
        }
    }
}
