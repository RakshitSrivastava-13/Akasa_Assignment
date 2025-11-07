package com.akasa.controller;

import com.akasa.dto.ApiResponse;
import com.akasa.entity.Category;
import com.akasa.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {
    
    @Autowired
    private ItemService itemService;
    
    @GetMapping
    public ResponseEntity<?> getAllCategories() {
        try {
            List<Category> categories = itemService.getAllCategories();
            return ResponseEntity.ok(new ApiResponse(true, "Categories retrieved successfully", categories));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}