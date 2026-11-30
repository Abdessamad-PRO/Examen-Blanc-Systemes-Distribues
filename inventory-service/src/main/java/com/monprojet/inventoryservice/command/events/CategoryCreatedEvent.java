package com.monprojet.inventoryservice.command.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class CategoryCreatedEvent {
    private String categoryId;
    private String name;
    private String description;
}
