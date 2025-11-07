package com.akasa.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDTO {
    private Long id;
    private String orderNumber;
    private BigDecimal totalAmount;
    private String status;
    private String deliveryStatus;
    private LocalDateTime orderDate;
    private List<OrderItemDTO> items;
}