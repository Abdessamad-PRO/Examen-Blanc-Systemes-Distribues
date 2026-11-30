package com.monprojet.customerservice.queries.contoller;

import com.monprojet.customerservice.queries.entities.CustomerView;
import com.monprojet.customerservice.queries.repository.CustomerViewRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerQueryController {
    private final CustomerViewRepository repository;

    public CustomerQueryController(CustomerViewRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerView> getCustomer(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<CustomerView> getAllCustomers() {
        return repository.findAll();
    }
}