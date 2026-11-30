package com.monprojet.inventoryservice.command.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProductReservedEvent {
    private String productId;
    private String orderId;
    private int quantity;
}
