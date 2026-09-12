package com.routrix.repository;

import com.routrix.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface VendorRepository extends JpaRepository<Vendor, UUID> {

    // powers the inline typeahead/quick-add search on the trip entry form
    List<Vendor> findByNameContainingIgnoreCase(String name);
}