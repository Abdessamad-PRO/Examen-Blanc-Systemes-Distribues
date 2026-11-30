package com.monprojet.customerservice.queries.handlers;

import com.monprojet.customerservice.events.CustomerCreatedEvent;
import com.monprojet.customerservice.queries.entities.CustomerView;
import com.monprojet.customerservice.queries.repository.CustomerViewRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomerEventHandler {
    private final CustomerViewRepository repository;

    public CustomerEventHandler(CustomerViewRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        CustomerView view = new CustomerView();
        view.setCustomerId(event.getCustomerId());
        view.setName(event.getName());
        view.setAddress(event.getAddress());
        view.setEmail(event.getEmail());
        view.setPhone(event.getPhone());
        repository.save(view);
    }
}