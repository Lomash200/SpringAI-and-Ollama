package com.recipe.service;

import com.recipe.model.Recipe;
import com.recipe.model.RecipeRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;

/**
 * CONCEPT: ChatClient + PromptTemplate + Output Parser
 *
 * This is the core of the Spring AI integration.
 * Three key Spring AI APIs are used here:
 *
 *   1. ChatClient       - sends prompts to the AI model
 *   2. PromptTemplate   - builds dynamic prompts with variables
 *   3. .entity()        - parses AI response into a Java object (Output Parser)
 *   4. .stream()        - streams the response token by token (Streaming)
 */
@Service
public class RecipeService {

    private static final Logger log = LoggerFactory.getLogger(RecipeService.class);

    // ChatClient is the main API - Spring AI auto-configures and injects it
    private final ChatClient chatClient;

    /**
     * CONCEPT: ChatClient.Builder
     *
     * Spring AI auto-creates a ChatClient.Builder bean based on your
     * application.properties. You use the builder to configure defaults
     * that apply to every call made through this client.
     */
    public RecipeService(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        You are Chef AI, a world-class culinary expert and creative recipe developer.
                        You create detailed, delicious, and practical recipes.
                        Always respond with accurate cooking times and measurements.
                        Be enthusiastic and encouraging in your chef tips!
                        """)
                .build();
    }

    // =========================================================
    //  METHOD 1: Generate a full structured Recipe object
    //  CONCEPT: Output Parser - .entity(Recipe.class)
    // =========================================================
    public Recipe generateRecipe(RecipeRequest request) {
        log.debug("Generating recipe for ingredients: {}", request.ingredients());

        // CONCEPT: PromptTemplate
        // Define a template with {placeholders} for dynamic values
        String templateText = """
                Create a complete recipe using these ingredients: {ingredients}
                
                Requirements:
                - Cuisine style: {cuisine}
                - Dietary restrictions: {dietary}
                - Number of servings: {servings}
                
                Respond with a JSON object matching this exact structure:
                {{
                  "name": "Recipe Name",
                  "description": "Short appetizing description",
                  "cuisine": "Cuisine type",
                  "difficulty": "Easy|Medium|Hard",
                  "prepTimeMinutes": 15,
                  "cookTimeMinutes": 30,
                  "servings": 4,
                  "ingredients": ["200g chicken breast", "3 cloves garlic"],
                  "steps": ["Step 1: ...", "Step 2: ..."],
                  "chefTip": "A helpful pro tip for this recipe",
                  "tags": ["tag1", "tag2"]
                }}
                
                Return ONLY the JSON object, no extra text.
                """;

        // Create the template and fill in the variables
        PromptTemplate promptTemplate = new PromptTemplate(templateText);

        var prompt = promptTemplate.create(Map.of(
                "ingredients", String.join(", ", request.ingredients()),
                "cuisine",     request.cuisine().isBlank() ? "any" : request.cuisine(),
                "dietary",     request.dietary().isBlank() ? "none" : request.dietary(),
                "servings",    String.valueOf(request.servings())
        ));

        // CONCEPT: Output Parser
        // .entity(Recipe.class) tells Spring AI to:
        //   1. Send the prompt to OpenAI
        //   2. Parse the JSON response into a Recipe record
        //   3. Return it fully typed - no manual parsing!
        return chatClient
                .prompt(prompt)
                .call()
                .entity(Recipe.class);
    }

    // =========================================================
    //  METHOD 2: Stream a recipe suggestion as plain text
    //  CONCEPT: Streaming with Flux
    // =========================================================
    public Flux<String> streamRecipeSuggestion(String ingredients) {
        log.debug("Streaming recipe suggestion for: {}", ingredients);

        String prompt = String.format("""
                I have these ingredients: %s
                
                Give me 3 quick recipe ideas I could make with them.
                For each idea, give:
                - Recipe name
                - Why it works with these ingredients
                - Estimated cook time
                
                Be concise and enthusiastic!
                """, ingredients);

        // CONCEPT: Streaming
        // Instead of waiting for the full response (blocking),
        // .stream().content() returns a Flux<String> - a reactive stream
        // that emits tokens as they arrive from OpenAI.
        // The client (browser) receives each word in real time!
        return chatClient
                .prompt(prompt)
                .stream()
                .content();
    }

    // =========================================================
    //  METHOD 3: Simple Q&A chat about cooking
    //  CONCEPT: Basic ChatClient usage
    // =========================================================
    public String askChef(String question) {
        log.debug("Cooking question: {}", question);

        // The simplest Spring AI call possible:
        //   .prompt(text)  - sets the user message
        //   .call()        - sends to AI (blocking)
        //   .content()     - gets the response as a String
        return chatClient
                .prompt(question)
                .call()
                .content();
    }
}
