package com.routrix.repository;

import com.routrix.model.TripChargeItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TripChargeItemRepository extends JpaRepository<TripChargeItem, UUID> {

    List<TripChargeItem> findByTripId(UUID tripId);

    // ad-hoc charges billed straight to a customer, not tied to any trip
    List<TripChargeItem> findByCustomerIdAndTripIsNull(UUID customerId);
}