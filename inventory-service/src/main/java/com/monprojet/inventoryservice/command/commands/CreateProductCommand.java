package com.monprojet.inventoryservice.command.commands;

import com.monprojet.inventoryservice.command.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;

@Data @NoArgsConstructor @AllArgsConstructor
public class CreateProductCommand {
    @TargetAggregateIdentifier
    private String productId;
    private String name;
    private BigDecimal price;
    private int stockQuantity;
    private ProductStatus status;
    private String categoryId;
}
