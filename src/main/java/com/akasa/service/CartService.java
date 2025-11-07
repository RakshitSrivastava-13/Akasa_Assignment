package com.akasa.service;

import com.akasa.dto.AddToCartRequest;
import com.akasa.dto.CartDTO;
import com.akasa.dto.CartItemDTO;
import com.akasa.entity.*;
import com.akasa.repository.*;
import com.akasa.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    
    @Autowired
    private CartRepository cartRepository;
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Transactional
    public CartDTO addToCart(AddToCartRequest request, UserPrincipal userPrincipal) {
        User user = userRepository.findById(userPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Item item = itemRepository.findById(request.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found"));
        
        // Check stock availability
        if (!item.getIsAvailable()) {
            throw new RuntimeException("Item is not available");
        }
        
        if (item.getStock() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock. Available: " + item.getStock());
        }
        
        // Get or create cart for this session
        Cart cart;
        if (request.getSessionId() != null && !request.getSessionId().isEmpty()) {
            cart = cartRepository.findByUserIdAndSessionIdAndIsActiveTrue(user.getId(), request.getSessionId())
                    .orElseGet(() -> createNewCart(user, request.getSessionId()));
        } else {
            cart = cartRepository.findByUserIdAndIsActiveTrue(user.getId())
                    .orElseGet(() -> createNewCart(user, null));
        }
        
        // Check if item already exists in cart
        Optional<CartItem> existingCartItem = cartItemRepository.findByCartIdAndItemId(cart.getId(), item.getId());
        
        if (existingCartItem.isPresent()) {
            CartItem cartItem = existingCartItem.get();
            int newQuantity = cartItem.getQuantity() + request.getQuantity();
            
            if (item.getStock() < newQuantity) {
                throw new RuntimeException("Cannot add more. Total quantity exceeds available stock: " + item.getStock());
            }
            
            cartItem.setQuantity(newQuantity);
            cartItemRepository.save(cartItem);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setItem(item);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(item.getPrice());
            cartItemRepository.save(cartItem);
        }
        
        cart.setUpdatedAt(LocalDateTime.now());
        cartRepository.save(cart);
        
        return getCart(userPrincipal, request.getSessionId());
    }
    
    private Cart createNewCart(User user, String sessionId) {
        Cart cart = new Cart();
        cart.setUser(user);
        cart.setSessionId(sessionId);
        cart.setIsActive(true);
        return cartRepository.save(cart);
    }
    
    public CartDTO getCart(UserPrincipal userPrincipal, String sessionId) {
        User user = userRepository.findById(userPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Cart cart;
        if (sessionId != null && !sessionId.isEmpty()) {
            cart = cartRepository.findByUserIdAndSessionIdAndIsActiveTrue(user.getId(), sessionId)
                    .orElse(null);
        } else {
            cart = cartRepository.findByUserIdAndIsActiveTrue(user.getId())
                    .orElse(null);
        }
        
        if (cart == null) {
            CartDTO emptyCart = new CartDTO();
            emptyCart.setItems(new ArrayList<>());
            emptyCart.setTotalAmount(BigDecimal.ZERO);
            emptyCart.setTotalItems(0);
            return emptyCart;
        }
        
        return convertToDTO(cart);
    }
    
    @Transactional
    public CartDTO updateCartItemQuantity(Long cartItemId, Integer quantity, UserPrincipal userPrincipal) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        if (!cartItem.getCart().getUser().getId().equals(userPrincipal.getId())) {
            throw new RuntimeException("Unauthorized access");
        }
        
        Item item = cartItem.getItem();
        
        if (quantity <= 0) {
            cartItemRepository.delete(cartItem);
        } else {
            if (item.getStock() < quantity) {
                throw new RuntimeException("Insufficient stock. Available: " + item.getStock());
            }
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);
        }
        
        Cart cart = cartItem.getCart();
        cart.setUpdatedAt(LocalDateTime.now());
        cartRepository.save(cart);
        
        return getCart(userPrincipal, cart.getSessionId());
    }
    
    @Transactional
    public void removeFromCart(Long cartItemId, UserPrincipal userPrincipal) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        if (!cartItem.getCart().getUser().getId().equals(userPrincipal.getId())) {
            throw new RuntimeException("Unauthorized access");
        }
        
        cartItemRepository.delete(cartItem);
    }
    
    @Transactional
    public void clearCart(UserPrincipal userPrincipal, String sessionId) {
        Cart cart;
        if (sessionId != null && !sessionId.isEmpty()) {
            cart = cartRepository.findByUserIdAndSessionIdAndIsActiveTrue(userPrincipal.getId(), sessionId)
                    .orElseThrow(() -> new RuntimeException("Cart not found"));
        } else {
            cart = cartRepository.findByUserIdAndIsActiveTrue(userPrincipal.getId())
                    .orElseThrow(() -> new RuntimeException("Cart not found"));
        }
        
        cartItemRepository.deleteByCartId(cart.getId());
    }
    
    private CartDTO convertToDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setId(cart.getId());
        
        List<CartItemDTO> itemDTOs = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        int totalItems = 0;
        
        for (CartItem cartItem : cart.getCartItems()) {
            CartItemDTO itemDTO = new CartItemDTO();
            itemDTO.setId(cartItem.getId());
            itemDTO.setItemId(cartItem.getItem().getId());
            itemDTO.setItemName(cartItem.getItem().getName());
            itemDTO.setItemDescription(cartItem.getItem().getDescription());
            itemDTO.setQuantity(cartItem.getQuantity());
            itemDTO.setPrice(cartItem.getPrice());
            itemDTO.setSubtotal(cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
            itemDTO.setIsAvailable(cartItem.getItem().getIsAvailable());
            itemDTO.setAvailableStock(cartItem.getItem().getStock());
            
            itemDTOs.add(itemDTO);
            totalAmount = totalAmount.add(itemDTO.getSubtotal());
            totalItems += cartItem.getQuantity();
        }
        
        dto.setItems(itemDTOs);
        dto.setTotalAmount(totalAmount);
        dto.setTotalItems(totalItems);
        
        return dto;
    }
}