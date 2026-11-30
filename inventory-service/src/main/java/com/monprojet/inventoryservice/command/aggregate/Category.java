package com.monprojet.inventoryservice.command.aggregate;

import com.monprojet.inventoryservice.command.commands.CreateCategoryCommand;
import com.monprojet.inventoryservice.command.events.CategoryCreatedEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class Category {

    @AggregateIdentifier
    private String categoryId;
    private String name;
    private String description;

    @CommandHandler
    public Category(CreateCategoryCommand command) {
        apply(new CategoryCreatedEvent(command.getCategoryId(), command.getName(), command.getDescription()));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.categoryId = event.getCategoryId();
        this.name = event.getName();
        this.description = event.getDescription();
    }
}
