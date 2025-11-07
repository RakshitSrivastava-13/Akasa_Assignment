package com.akasa.controller;

import com.akasa.dto.ApiResponse;
import com.akasa.dto.ItemDTO;
import com.akasa.entity.Category;
import com.akasa.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*")
public class ItemController {
    
    @Autowired
    private ItemService itemService;
    
    @GetMapping
    public ResponseEntity<?> getAllItems() {
        try {
            List<ItemDTO> items = itemService.getAllItems();
            return ResponseEntity.ok(new ApiResponse(true, "Items retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getItemById(@PathVariable Long id) {
        try {
            ItemDTO item = itemService.getItemById(id);
            return ResponseEntity.ok(new ApiResponse(true, "Item retrieved successfully", item));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getItemsByCategory(@PathVariable Long categoryId) {
        try {
            List<ItemDTO> items = itemService.getItemsByCategory(categoryId);
            return ResponseEntity.ok(new ApiResponse(true, "Items retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<?> getItemsByType(@PathVariable String type) {
        try {
            List<ItemDTO> items = itemService.getItemsByType(type);
            return ResponseEntity.ok(new ApiResponse(true, "Items retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<?> searchItems(@RequestParam String query) {
        try {
            List<ItemDTO> items = itemService.searchItems(query);
            return ResponseEntity.ok(new ApiResponse(true, "Items retrieved successfully", items));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}