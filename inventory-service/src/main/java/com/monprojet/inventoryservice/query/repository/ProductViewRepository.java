package com.monprojet.inventoryservice.query.repository;

import com.monprojet.inventoryservice.query.entity.ProductView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductViewRepository extends JpaRepository<ProductView, String> {
}
