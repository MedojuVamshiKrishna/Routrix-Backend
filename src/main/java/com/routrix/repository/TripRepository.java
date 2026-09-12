package com.routrix.repository;

import com.routrix.enums.TripStatus;
import com.routrix.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TripRepository extends JpaRepository<Trip, UUID> {

    // core query for invoice generation: all trips for a customer in a billing period
    List<Trip> findByCustomerIdAndTripDateBetween(UUID customerId, LocalDate start, LocalDate end);

    List<Trip> findByStatus(TripStatus status);

    List<Trip> findByTripDateBetween(LocalDate start, LocalDate end); // dashboard date-range filter
}