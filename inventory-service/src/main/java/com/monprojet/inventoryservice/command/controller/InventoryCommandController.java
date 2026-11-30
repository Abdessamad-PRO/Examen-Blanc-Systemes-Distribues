package com.monprojet.inventoryservice.command.controller;

import com.monprojet.inventoryservice.command.commands.CreateCategoryCommand;
import com.monprojet.inventoryservice.command.commands.CreateProductCommand;
import com.monprojet.inventoryservice.command.commands.UpdateProductStockCommand;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
public class InventoryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/api/categories")
    public CompletableFuture<String> createCategory(@RequestBody CreateCategoryCommand command) {
        if (command.getCategoryId() == null || command.getCategoryId().isBlank()) {
            command.setCategoryId(UUID.randomUUID().toString());
        }
        return commandGateway.send(command);
    }

    @PostMapping("/api/products")
    public CompletableFuture<String> createProduct(@RequestBody CreateProductCommand command) {
        if (command.getProductId() == null || command.getProductId().isBlank()) {
            command.setProductId(UUID.randomUUID().toString());
        }
        return commandGateway.send(command);
    }

    @PutMapping("/api/products/{productId}/stock")
    public CompletableFuture<String> updateStock(@PathVariable String productId,
                                                 @RequestBody UpdateProductStockCommand command) {
        command.setProductId(productId);
        return commandGateway.send(command);
    }
}
