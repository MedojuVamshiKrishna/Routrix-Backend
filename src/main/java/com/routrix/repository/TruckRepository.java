package com.routrix.repository;

import com.routrix.model.Truck;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TruckRepository extends JpaRepository<Truck, UUID> {

    // powers the inline typeahead/quick-add search on the trip entry form
    List<Truck> findByTruckNumberContainingIgnoreCase(String truckNumber);

    // all trucks belonging to one vendor — this replaces the bidirectional
    // Vendor.trucks collection we deliberately didn't add on the entity
    List<Truck> findByVendorId(UUID vendorId);
}