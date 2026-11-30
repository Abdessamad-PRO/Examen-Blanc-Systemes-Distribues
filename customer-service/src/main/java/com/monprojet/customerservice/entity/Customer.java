package com.monprojet.customerservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Customer {
    @Id
    private String id;
    @Column(nullable = false, length = 128)
    private String name;
    @Column(nullable = false, length = 128)
    private String email;
    @Column(length = 32)
    private String phone;
    @Column(length = 255)
    private String address;
    @Column(nullable = false)
    private boolean active;
    private long createdAt;
    private long updatedAt;
}
