package com.monprojet.customerservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerCreatedEvent {
    private  String customerId;
    private  String name;
    private  String address;
    private  String email;
    private  String phone;
}