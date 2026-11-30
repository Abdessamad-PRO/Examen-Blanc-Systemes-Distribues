package com.monprojet.inventoryservice.command.events;

import com.monprojet.inventoryservice.command.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProductCreatedEvent {
    private String productId;
    private String name;
    private BigDecimal price;
    private int stockQuantity;
    private ProductStatus status;
    private String categoryId;
}
