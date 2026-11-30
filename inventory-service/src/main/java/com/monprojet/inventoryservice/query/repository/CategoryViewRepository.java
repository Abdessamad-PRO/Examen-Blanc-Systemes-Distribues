package com.monprojet.inventoryservice.query.repository;

import com.monprojet.inventoryservice.query.entity.CategoryView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryViewRepository extends JpaRepository<CategoryView, String> {
}
