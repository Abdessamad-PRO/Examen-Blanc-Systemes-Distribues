package com.monprojet.inventoryservice.command.events;

import com.monprojet.inventoryservice.command.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProductStockUpdatedEvent {
    private String productId;
    private int newQuantity;
    private ProductStatus newStatus;
}
