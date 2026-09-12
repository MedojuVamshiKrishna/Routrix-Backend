package com.routrix.repository;

import com.routrix.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    // powers the inline typeahead/quick-add search on the trip entry form
    List<Customer> findByNameContainingIgnoreCase(String name);
}