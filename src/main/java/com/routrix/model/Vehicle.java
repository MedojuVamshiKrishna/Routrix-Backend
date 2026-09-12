package com.routrix.model;

import com.routrix.enums.VehicleOwnershipType;
import com.routrix.enums.VehicleStatus;
import com.routrix.model.validation.RegexPatterns;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "vehicles", uniqueConstraints = {
        @UniqueConstraint(name = "uk_vehicles_reg_no", columnNames = "registration_number")
})
@EntityListeners(AuditingEntityListener.class)
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "Registration number is required")
    @Pattern(regexp = RegexPatterns.VEHICLE_REG_NO,
            message = "Registration number must match a valid Indian format, e.g. TS15UC2297")
    @Column(name = "registration_number", nullable = false, length = 15, unique = true)
    private String registrationNumber;

    @NotBlank(message = "Vehicle type is required")
    @Size(max = 50)
    @Column(name = "type", nullable = false, length = 50)
    private String type;

    @NotNull(message = "Capacity is required")
    @DecimalMin(value = "0.1", message = "Capacity must be greater than zero")
    @Column(name = "capacity_tons", nullable = false, precision = 6, scale = 2)
    private BigDecimal capacityTons;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "ownership_type", nullable = false, length = 20)
    private VehicleOwnershipType ownershipType;

    @Column(name = "rc_expiry")
    private LocalDate rcExpiry;

    @Column(name = "insurance_expiry")
    private LocalDate insuranceExpiry;

    @Column(name = "permit_expiry")
    private LocalDate permitExpiry;

    @Column(name = "fitness_expiry")
    private LocalDate fitnessExpiry;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private VehicleStatus status = VehicleStatus.ACTIVE;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}