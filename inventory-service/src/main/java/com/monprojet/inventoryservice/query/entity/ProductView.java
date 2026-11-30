package com.monprojet.inventoryservice.query.entity;

import com.monprojet.inventoryservice.command.enums.ProductStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data @NoArgsConstructor @AllArgsConstructor
public class ProductView {
    @Id
    private String productId;
    private String name;
    private BigDecimal price;
    private int stockQuantity;
    private ProductStatus status;
    private String categoryId;
}
