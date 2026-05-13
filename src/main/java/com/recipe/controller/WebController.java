package com.recipe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * This simple controller serves the main HTML page (index.html via Thymeleaf).
 * When you open http://localhost:8080 in your browser, this runs.
 */
@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        return "index";  // Maps to src/main/resources/templates/index.html
    }
}
