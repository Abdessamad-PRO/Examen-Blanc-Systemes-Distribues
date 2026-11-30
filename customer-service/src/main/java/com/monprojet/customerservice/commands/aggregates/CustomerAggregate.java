package com.monprojet.customerservice.commands.aggregates;

import com.monprojet.customerservice.commands.commands.CreateCustomerCommand;
import com.monprojet.customerservice.events.CustomerCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class CustomerAggregate {
    @AggregateIdentifier
    private String customerId;
    private String name;
    private String address;
    private String email;
    private String phone;

    public CustomerAggregate() {}

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getCustomerId(),
                command.getName(),
                command.getAddress(),
                command.getEmail(),
                command.getPhone()
        ));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.customerId = event.getCustomerId();
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }
}