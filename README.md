# 🍳 Chef AI — Spring AI Recipe Generator

A complete Spring AI learning project. Enter your ingredients, get a full AI-generated recipe with steps, timing, and a chef's tip.

---

## What You'll Learn

| Feature | Where | Spring AI API Used |
|---|---|---|
| Basic chat | `RecipeService.askChef()` | `chatClient.prompt().call().content()` |
| Prompt Templates | `RecipeService.generateRecipe()` | `PromptTemplate` + `Map.of()` |
| Structured Output | `RecipeService.generateRecipe()` | `.entity(Recipe.class)` |
| Streaming | `RecipeService.streamRecipeSuggestion()` | `.stream().content()` → `Flux<String>` |

---

## Project Structure

```
spring-ai-recipe/
├── pom.xml                                          ← Dependencies
├── src/main/
│   ├── java/com/recipe/
│   │   ├── SpringAiRecipeApplication.java           ← Entry point
│   │   ├── controller/
│   │   │   ├── RecipeController.java                ← REST API (3 endpoints)
│   │   │   └── WebController.java                   ← Serves the HTML page
│   │   ├── service/
│   │   │   └── RecipeService.java                   ← Spring AI logic ⭐
│   │   └── model/
│   │       ├── Recipe.java                          ← Output record
│   │       └── RecipeRequest.java                   ← Input record
│   └── resources/
│       ├── application.properties                   ← Config + API key
│       └── templates/
│           └── index.html                           ← Web UI
└── src/test/
    └── java/com/recipe/
        └── RecipeServiceTest.java                   ← Tests
```

---

## Setup & Run

### Step 1 — Get an OpenAI API Key
Go to https://platform.openai.com/api-keys and create a key.

### Step 2 — Set your API key

**Option A: Environment variable (recommended)**
```bash
export OPENAI_API_KEY=sk-your-key-here
```

**Option B: Edit application.properties directly**
```properties
spring.ai.openai.api-key=sk-your-key-here
```

### Step 3 — Run the app
```bash
./mvnw spring-boot:run
```

### Step 4 — Open your browser
```
http://localhost:8080
```

---

## API Endpoints

### 1. Generate a Recipe (Structured Output)
```bash
curl -X POST http://localhost:8080/api/recipe/generate \
  -H "Content-Type: application/json" \
  -d '{
    "ingredients": ["chicken", "garlic", "lemon", "olive oil"],
    "cuisine": "Italian",
    "dietary": "none",
    "servings": 4
  }'
```

### 2. Stream Recipe Ideas
```bash
curl http://localhost:8080/api/recipe/stream?ingredients=pasta,tomato,basil
```

### 3. Ask Chef AI
```bash
curl "http://localhost:8080/api/recipe/ask?q=How+do+I+make+pasta+al+dente"
```

---

## Key Spring AI Concepts

### ChatClient — the main API
```java
// Build once, inject everywhere
ChatClient chatClient = builder
    .defaultSystem("You are a chef...")
    .build();

// Use it
String response = chatClient
    .prompt("Make a pasta recipe")
    .call()
    .content();
```

### PromptTemplate — dynamic prompts
```java
PromptTemplate template = new PromptTemplate("Cook {ingredient} in {style} style");
Prompt prompt = template.create(Map.of("ingredient", "chicken", "style", "Thai"));
```

### Output Parser — structured output
```java
// AI response automatically parsed into your Java record!
Recipe recipe = chatClient
    .prompt(prompt)
    .call()
    .entity(Recipe.class);
```

### Streaming — real-time responses
```java
Flux<String> stream = chatClient
    .prompt("Give me 3 recipe ideas")
    .stream()
    .content();
```

---

## Next Steps (extend the project!)

1. **Add RAG** — Store recipes in a VectorStore, retrieve similar ones
2. **Image Generation** — Add DALL-E to generate a recipe photo
3. **Chat Memory** — Use `MessageChatMemoryAdvisor` for multi-turn conversation
4. **Function Calling** — Add a function to look up ingredient nutrition info
5. **Switch Models** — Change `spring.ai.openai` to `spring.ai.anthropic` and use Claude

---

## Requirements

- Java 21+
- Maven 3.8+
- OpenAI API Key
