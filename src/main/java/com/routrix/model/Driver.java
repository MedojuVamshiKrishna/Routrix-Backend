package com.routrix.model;

import com.routrix.enums.DriverStatus;
import com.routrix.model.validation.RegexPatterns;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "drivers")
@EntityListeners(AuditingEntityListener.class)
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "Driver name is required")
    @Size(max = 100)
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = RegexPatterns.INDIAN_MOBILE,
            message = "Phone must be a valid 10-digit Indian mobile number")
    @Column(name = "phone", nullable = false, length = 10)
    private String phone;

    @NotBlank(message = "License number is required")
    @Pattern(regexp = RegexPatterns.DRIVING_LICENSE, message = "License number format looks invalid")
    @Column(name = "license_number", nullable = false, unique = true, length = 20)
    private String licenseNumber;

    @NotBlank(message = "License type is required")
    @Size(max = 20)
    @Column(name = "license_type", nullable = false, length = 20)
    private String licenseType;

    @NotNull(message = "License expiry is required")
    @Column(name = "license_expiry", nullable = false)
    private LocalDate licenseExpiry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_vehicle_id")
    private Vehicle assignedVehicle;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private DriverStatus status = DriverStatus.ACTIVE;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}