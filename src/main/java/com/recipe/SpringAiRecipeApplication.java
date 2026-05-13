package com.recipe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
// This single annotation bootstraps the entire Spring context
@SpringBootApplication
public class SpringAiRecipeApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAiRecipeApplication.class, args);
        System.out.println("\n✅ Spring AI Recipe Generator is running!");
        System.out.println("🌐 Open your browser at: http://localhost:8080\n");
    }
}
