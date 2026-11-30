package com.monprojet.inventoryservice.query.controller;

import com.monprojet.inventoryservice.query.entity.CategoryView;
import com.monprojet.inventoryservice.query.entity.ProductView;
import com.monprojet.inventoryservice.query.repository.CategoryViewRepository;
import com.monprojet.inventoryservice.query.repository.ProductViewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class InventoryQueryController {

    private final CategoryViewRepository categoryRepo;
    private final ProductViewRepository productRepo;

    @GetMapping("/categories")
    public List<CategoryView> getAllCategories() { return categoryRepo.findAll(); }

    @GetMapping("/categories/{id}")
    public ResponseEntity<CategoryView> getCategory(@PathVariable String id) {
        return categoryRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/products")
    public List<ProductView> getAllProducts() { return productRepo.findAll(); }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductView> getProduct(@PathVariable String id) {
        return productRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
