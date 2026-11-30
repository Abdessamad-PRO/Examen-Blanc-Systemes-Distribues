package com.monprojet.inventoryservice.command.aggregate;

import com.monprojet.inventoryservice.command.commands.CreateProductCommand;
import com.monprojet.inventoryservice.command.commands.ReserveProductCommand;
import com.monprojet.inventoryservice.command.commands.UpdateProductStockCommand;
import com.monprojet.inventoryservice.command.enums.ProductStatus;
import com.monprojet.inventoryservice.command.events.ProductCreatedEvent;
import com.monprojet.inventoryservice.command.events.ProductReservedEvent;
import com.monprojet.inventoryservice.command.events.ProductStockUpdatedEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class Product {

    @AggregateIdentifier
    private String productId;
    private String name;
    private BigDecimal price;
    private int stockQuantity;
    private ProductStatus status;
    private String categoryId;

    @CommandHandler
    public Product(CreateProductCommand command) {
        apply(new ProductCreatedEvent(
            command.getProductId(),
            command.getName(),
            command.getPrice(),
            command.getStockQuantity(),
            command.getStatus(),
            command.getCategoryId()
        ));
    }

    @CommandHandler
    public void handle(UpdateProductStockCommand command) {
        if (command.getNewQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        ProductStatus newStatus = command.getNewQuantity() > 0
            ? ProductStatus.AVAILABLE
            : ProductStatus.OUT_OF_STOCK;
        apply(new ProductStockUpdatedEvent(this.productId, command.getNewQuantity(), newStatus));
    }

    @CommandHandler
    public void handle(ReserveProductCommand command) {
        if (this.stockQuantity < command.getQuantity()) {
            throw new IllegalStateException("Not enough stock for product " + this.productId);
        }
        apply(new ProductReservedEvent(this.productId, command.getOrderId(), command.getQuantity()));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.productId = event.getProductId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.stockQuantity = event.getStockQuantity();
        this.status = event.getStatus();
        this.categoryId = event.getCategoryId();
    }

    @EventSourcingHandler
    public void on(ProductStockUpdatedEvent event) {
        this.stockQuantity = event.getNewQuantity();
        this.status = event.getNewStatus();
    }

    @EventSourcingHandler
    public void on(ProductReservedEvent event) {
        this.stockQuantity -= event.getQuantity();
        if (this.stockQuantity == 0) {
            this.status = ProductStatus.OUT_OF_STOCK;
        }
    }
}
