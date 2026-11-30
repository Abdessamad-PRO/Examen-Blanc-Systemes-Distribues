package com.monprojet.customerservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import javax.annotation.Nonnull;

@AllArgsConstructor @Getter
public class CreateCustomerCommand {
    @TargetAggregateIdentifier
    private  String customerId;
    private  String name;
    private  String address;
    private  String email;
    private  String phone;

}
