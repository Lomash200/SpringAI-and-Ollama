# 🍳 Chef AI — Spring AI Recipe Generator (Ollama Edition)

An AI-powered Recipe Generator built using Spring Boot + Spring AI + Ollama.

Enter your ingredients and get:
- 🍝 Complete AI-generated recipes
- 🧑‍🍳 Step-by-step cooking instructions
- ⏱️ Cooking & preparation time
- 💡 Chef tips
- ⚡ Real-time streaming responses

This project demonstrates how to integrate Local LLMs with Spring AI without using paid APIs.

---

# 🚀 Tech Stack

- Java 21
- Spring Boot 3.3.5
- Spring AI 1.0.0
- Ollama
- Phi3 Local LLM
- Maven
- Thymeleaf
- WebFlux (Reactive Streaming)

---

# ✨ Features

| Feature | Description |
|---|---|
| AI Recipe Generation | Generate structured recipes using AI |
| Streaming Responses | Stream recipe ideas in real time |
| Prompt Templates | Dynamic prompt creation |
| Structured Output Parsing | Convert AI response directly into Java objects |
| Local AI Integration | Uses Ollama locally (No OpenAI billing required) |
| Interactive UI | Simple and modern frontend |

---

# 📚 Spring AI Concepts Used

| Feature | Where | Spring AI API Used |
|---|---|---|
| Basic Chat | `RecipeService.askChef()` | `chatClient.prompt().call().content()` |
| Prompt Templates | `RecipeService.generateRecipe()` | `PromptTemplate + Map.of()` |
| Structured Output | `RecipeService.generateRecipe()` | `.entity(Recipe.class)` |
| Streaming | `RecipeService.streamRecipeSuggestion()` | `.stream().content()` → `Flux<String>` |
| Provider Switching | OpenAI → Ollama | Spring AI abstraction |

---

# 📁 Project Structure

```text
spring-ai-recipe/
├── pom.xml
├── src/main/
│   ├── java/com/recipe/
│   │   ├── SpringAiRecipeApplication.java
│   │   ├── controller/
│   │   │   ├── RecipeController.java
│   │   │   └── WebController.java
│   │   ├── service/
│   │   │   └── RecipeService.java
│   │   └── model/
│   │       ├── Recipe.java
│   │       └── RecipeRequest.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           └── index.html
└── src/test/
````

---

# ⚙️ Setup & Run

## Step 1 — Install Ollama

Download and install Ollama:

[https://ollama.com/download](https://ollama.com/download)

---

## Step 2 — Download Phi3 Model

Open terminal:

```bash
ollama run phi3
```

This downloads the Phi3 local AI model.

After installation you should see:

```text
>>> Send a message
```

Keep this terminal running.

---

## Step 3 — Configure application.properties

```properties
spring.ai.ollama.base-url=http://localhost:11434

spring.ai.ollama.chat.options.model=phi3
spring.ai.ollama.chat.options.temperature=0.3

server.port=8080

logging.level.org.springframework.ai=DEBUG
logging.level.com.recipe=DEBUG
```

---

## Step 4 — Run Spring Boot Application

Open a new terminal:

```bash
mvn spring-boot:run
```

---

## Step 5 — Open Browser

```text
http://localhost:8080
```

---

# 🔥 API Endpoints

## 1️⃣ Generate Recipe

### POST

```http
/api/recipe/generate
```

### Request Body

```json
{
  "ingredients": ["pasta", "garlic", "olive oil"],
  "cuisine": "Italian",
  "dietary": "Vegetarian",
  "servings": 2
}
```

---

## 2️⃣ Stream Recipe Suggestions

### GET

```http
/api/recipe/stream?ingredients=pasta,tomato,basil
```

Returns streaming AI responses using Server-Sent Events (SSE).

---

## 3️⃣ Ask Chef AI

### GET

```http
/api/recipe/ask?q=How do I make pasta al dente?
```

---

# 🧠 Key Spring AI Concepts

## ChatClient

```java
ChatClient chatClient = builder
    .defaultSystem("You are a professional chef...")
    .build();
```

---

## PromptTemplate

```java
PromptTemplate template =
    new PromptTemplate("Cook {ingredient} in {style} style");
```

---

## Structured Output Parsing

```java
Recipe recipe = chatClient
    .prompt(prompt)
    .call()
    .entity(Recipe.class);
```

---

## Streaming Responses

```java
Flux<String> stream = chatClient
    .prompt("Give me recipe ideas")
    .stream()
    .content();
```

---

# 🎯 What I Learned

* Spring AI integration
* Local LLM integration using Ollama
* Reactive Streaming with WebFlux
* Prompt Engineering
* Structured AI responses
* Provider switching in Spring AI
* REST API development using Spring Boot

---

# 🚀 Future Improvements

* JWT Authentication
* Save recipes using MySQL
* AI Chat Memory
* Recipe History
* Image Generation
* RAG (Retrieval-Augmented Generation)
* Docker Deployment
* Swagger/OpenAPI

---

# 💻 Requirements

* Java 21+
* Maven 3.8+
* Ollama Installed
* Phi3 Model Downloaded

---

# 👨‍💻 Author

Lomash Badole

Java Backend Developer | Spring Boot | Spring AI | REST APIs
