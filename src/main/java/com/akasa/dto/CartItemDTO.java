package com.akasa.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CartItemDTO {
    private Long id;
    private Long itemId;
    private String itemName;
    private String itemDescription;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subtotal;
    private Boolean isAvailable;
    private Integer availableStock;
}