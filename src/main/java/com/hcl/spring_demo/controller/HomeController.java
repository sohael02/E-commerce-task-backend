package com.hcl.spring_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "Open /products to see all products or /products/pagination?page=0&size=5 for pagination.";
    }
}
