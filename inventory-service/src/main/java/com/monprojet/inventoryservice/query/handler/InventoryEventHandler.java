package com.monprojet.inventoryservice.query.handler;

import com.monprojet.inventoryservice.command.events.*;
import com.monprojet.inventoryservice.query.entity.CategoryView;
import com.monprojet.inventoryservice.query.entity.ProductView;
import com.monprojet.inventoryservice.query.repository.CategoryViewRepository;
import com.monprojet.inventoryservice.query.repository.ProductViewRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventHandler {

    private final CategoryViewRepository categoryRepo;
    private final ProductViewRepository productRepo;

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        categoryRepo.save(new CategoryView(event.getCategoryId(), event.getName(), event.getDescription()));
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        productRepo.save(new ProductView(
            event.getProductId(),
            event.getName(),
            event.getPrice(),
            event.getStockQuantity(),
            event.getStatus(),
            event.getCategoryId()
        ));
    }

    @EventHandler
    public void on(ProductStockUpdatedEvent event) {
        productRepo.findById(event.getProductId()).ifPresent(p -> {
            p.setStockQuantity(event.getNewQuantity());
            p.setStatus(event.getNewStatus());
            productRepo.save(p);
        });
    }

    @EventHandler
    public void on(ProductReservedEvent event) {
        productRepo.findById(event.getProductId()).ifPresent(p -> {
            p.setStockQuantity(p.getStockQuantity() - event.getQuantity());
            productRepo.save(p);
        });
    }
}
