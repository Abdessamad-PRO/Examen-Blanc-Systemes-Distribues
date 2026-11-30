package com.monprojet.customerservice.queries.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "customers")
@AllArgsConstructor
@NoArgsConstructor
@Builder @Getter @Setter
public class CustomerView {
    @Id
    private String customerId;
    private String name;
    private String address;
    private String email;
    private String phone;

}