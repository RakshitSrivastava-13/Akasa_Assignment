package com.akasa.controller;

import com.akasa.dto.AddToCartRequest;
import com.akasa.dto.ApiResponse;
import com.akasa.dto.CartDTO;
import com.akasa.security.UserPrincipal;
import com.akasa.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@Valid @RequestBody AddToCartRequest request,
                                       @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            CartDTO cart = cartService.addToCart(request, userPrincipal);
            return ResponseEntity.ok(new ApiResponse(true, "Item added to cart successfully", cart));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping
    public ResponseEntity<?> getCart(@RequestParam(required = false) String sessionId,
                                     @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            CartDTO cart = cartService.getCart(userPrincipal, sessionId);
            return ResponseEntity.ok(new ApiResponse(true, "Cart retrieved successfully", cart));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @PutMapping("/item/{cartItemId}")
    public ResponseEntity<?> updateCartItemQuantity(@PathVariable Long cartItemId,
                                                    @RequestParam Integer quantity,
                                                    @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            CartDTO cart = cartService.updateCartItemQuantity(cartItemId, quantity, userPrincipal);
            return ResponseEntity.ok(new ApiResponse(true, "Cart updated successfully", cart));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @DeleteMapping("/item/{cartItemId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long cartItemId,
                                           @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            cartService.removeFromCart(cartItemId, userPrincipal);
            return ResponseEntity.ok(new ApiResponse(true, "Item removed from cart successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @DeleteMapping("/clear")
    public ResponseEntity<?> clearCart(@RequestParam(required = false) String sessionId,
                                      @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            cartService.clearCart(userPrincipal, sessionId);
            return ResponseEntity.ok(new ApiResponse(true, "Cart cleared successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}