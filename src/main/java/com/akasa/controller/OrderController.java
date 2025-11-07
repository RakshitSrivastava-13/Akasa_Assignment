package com.akasa.controller;

import com.akasa.dto.ApiResponse;
import com.akasa.dto.OrderDTO;
import com.akasa.security.UserPrincipal;
import com.akasa.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestParam(required = false) String sessionId,
                                     @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            OrderDTO order = orderService.checkout(userPrincipal, sessionId);
            return ResponseEntity.ok(new ApiResponse(true, "Order placed successfully", order));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/history")
    public ResponseEntity<?> getOrderHistory(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            List<OrderDTO> orders = orderService.getOrderHistory(userPrincipal);
            return ResponseEntity.ok(new ApiResponse(true, "Order history retrieved successfully", orders));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<?> getOrderById(@PathVariable Long orderId,
                                         @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            OrderDTO order = orderService.getOrderById(orderId, userPrincipal);
            return ResponseEntity.ok(new ApiResponse(true, "Order retrieved successfully", order));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<?> getOrderByOrderNumber(@PathVariable String orderNumber,
                                                   @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            OrderDTO order = orderService.getOrderByOrderNumber(orderNumber, userPrincipal);
            return ResponseEntity.ok(new ApiResponse(true, "Order retrieved successfully", order));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}