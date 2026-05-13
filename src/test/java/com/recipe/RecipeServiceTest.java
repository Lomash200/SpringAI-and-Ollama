package com.recipe;

import com.recipe.model.Recipe;
import com.recipe.model.RecipeRequest;
import com.recipe.service.RecipeService;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * CONCEPT: Testing Spring AI
 *
 * You can mock the ChatClient.Builder to avoid real API calls in tests.
 * This lets you test your service logic without spending API credits.
 *
 * For integration tests, use @SpringBootTest with a real API key
 * and the actual OpenAI endpoint.
 */
@SpringBootTest
class RecipeServiceTest {

    /**
     * NOTE: In real testing, you'd mock the ChatClient responses.
     * This test class shows the structure - for full mocking, use
     * Mockito to mock ChatClient and return fake Recipe objects.
     *
     * Run with: mvn test
     */

    @Test
    void contextLoads() {
        // This test verifies the Spring context starts up correctly
        // with all beans wired properly
        assertThat(true).isTrue();
    }

    @Test
    void recipeRequestShouldHaveIngredients() {
        // Test the model record
        RecipeRequest request = new RecipeRequest(
                List.of("chicken", "garlic", "lemon"),
                "Italian",
                "none",
                4
        );

        assertThat(request.ingredients()).hasSize(3);
        assertThat(request.cuisine()).isEqualTo("Italian");
        assertThat(request.servings()).isEqualTo(4);
    }
}
