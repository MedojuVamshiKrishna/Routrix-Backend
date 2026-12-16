package com.routrix.repository;

import com.routrix.model.Client;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {

    // powers the inline typeahead/quick-add search on the trip entry form
    List<Client> findByNameContainingIgnoreCase(String name);
}