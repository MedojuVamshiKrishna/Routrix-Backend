package com.routrix.repository;

import com.routrix.enums.VehicleStatus;
import com.routrix.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {

    Optional<Vehicle> findByRegistrationNumber(String registrationNumber);

    // for the OWN-trip dropdown — don't show inactive/under-maintenance vehicles
    List<Vehicle> findByStatus(VehicleStatus status);
}