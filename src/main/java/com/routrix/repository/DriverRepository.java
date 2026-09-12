package com.routrix.repository;

import com.routrix.enums.DriverStatus;
import com.routrix.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DriverRepository extends JpaRepository<Driver, UUID> {

    // powers the inline typeahead/quick-add search on the trip entry form
    List<Driver> findByNameContainingIgnoreCase(String name);

    List<Driver> findByStatus(DriverStatus status);

    // dashboard alert: licenses expiring soon (FR-12 style check)
    List<Driver> findByLicenseExpiryBefore(java.time.LocalDate cutoffDate);
}