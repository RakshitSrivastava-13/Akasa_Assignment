package com.akasa.service;

import com.akasa.dto.OrderDTO;
import com.akasa.dto.OrderItemDTO;
import com.akasa.entity.*;
import com.akasa.repository.*;
import com.akasa.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private CartRepository cartRepository;
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Transactional
    public OrderDTO checkout(UserPrincipal userPrincipal, String sessionId) {
        User user = userRepository.findById(userPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Get the cart
        Cart cart;
        if (sessionId != null && !sessionId.isEmpty()) {
            cart = cartRepository.findByUserIdAndSessionIdAndIsActiveTrue(user.getId(), sessionId)
                    .orElseThrow(() -> new RuntimeException("Cart not found"));
        } else {
            cart = cartRepository.findByUserIdAndIsActiveTrue(user.getId())
                    .orElseThrow(() -> new RuntimeException("Cart not found"));
        }
        
        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }
        
        // Validate stock availability
        List<String> unavailableItems = new ArrayList<>();
        for (CartItem cartItem : cart.getCartItems()) {
            Item item = cartItem.getItem();
            if (!item.getIsAvailable()) {
                unavailableItems.add(item.getName() + " is not available");
            } else if (item.getStock() < cartItem.getQuantity()) {
                unavailableItems.add(item.getName() + " - Requested: " + cartItem.getQuantity() + 
                                   ", Available: " + item.getStock());
            }
        }
        
        if (!unavailableItems.isEmpty()) {
            throw new RuntimeException("Some items are not available: " + String.join(", ", unavailableItems));
        }
        
        // Create order
        Order order = new Order();
        order.setOrderNumber(generateOrderNumber());
        order.setUser(user);
        order.setStatus("CONFIRMED");
        order.setDeliveryStatus("NOT_DELIVERED");
        order.setOrderDate(LocalDateTime.now());
        
        BigDecimal totalAmount = BigDecimal.ZERO;
        Set<OrderItem> orderItems = new HashSet<>();
        
        // Create order items and deduct inventory
        for (CartItem cartItem : cart.getCartItems()) {
            Item item = cartItem.getItem();
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setItem(item);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice());
            
            orderItems.add(orderItem);
            
            // Deduct inventory
            item.setStock(item.getStock() - cartItem.getQuantity());
            if (item.getStock() <= 0) {
                item.setIsAvailable(false);
            }
            itemRepository.save(item);
            
            totalAmount = totalAmount.add(cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
        }
        
        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);
        
        Order savedOrder = orderRepository.save(order);
        
        // Clear the cart
        cartItemRepository.deleteByCartId(cart.getId());
        cart.setIsActive(false);
        cartRepository.save(cart);
        
        return convertToDTO(savedOrder);
    }
    
    public List<OrderDTO> getOrderHistory(UserPrincipal userPrincipal) {
        List<Order> orders = orderRepository.findByUserIdOrderByOrderDateDesc(userPrincipal.getId());
        return orders.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public OrderDTO getOrderById(Long orderId, UserPrincipal userPrincipal) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (!order.getUser().getId().equals(userPrincipal.getId())) {
            throw new RuntimeException("Unauthorized access");
        }
        
        return convertToDTO(order);
    }
    
    public OrderDTO getOrderByOrderNumber(String orderNumber, UserPrincipal userPrincipal) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (!order.getUser().getId().equals(userPrincipal.getId())) {
            throw new RuntimeException("Unauthorized access");
        }
        
        return convertToDTO(order);
    }
    
    private String generateOrderNumber() {
        return "ORD" + System.currentTimeMillis();
    }
    
    private OrderDTO convertToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setStatus(order.getStatus());
        dto.setDeliveryStatus(order.getDeliveryStatus());
        dto.setOrderDate(order.getOrderDate());
        
        List<OrderItemDTO> itemDTOs = new ArrayList<>();
        for (OrderItem orderItem : order.getOrderItems()) {
            OrderItemDTO itemDTO = new OrderItemDTO();
            itemDTO.setId(orderItem.getId());
            itemDTO.setItemId(orderItem.getItem().getId());
            itemDTO.setItemName(orderItem.getItem().getName());
            itemDTO.setQuantity(orderItem.getQuantity());
            itemDTO.setPrice(orderItem.getPrice());
            itemDTO.setSubtotal(orderItem.getPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity())));
            
            itemDTOs.add(itemDTO);
        }
        
        dto.setItems(itemDTOs);
        
        return dto;
    }
}