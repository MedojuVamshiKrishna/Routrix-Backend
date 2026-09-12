package com.routrix.model;

import com.routrix.enums.TripOwnershipType;
import com.routrix.enums.TripStatus;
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
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "trips")
@EntityListeners(AuditingEntityListener.class)
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotNull(message = "Trip date is required")
    @Column(name = "trip_date", nullable = false)
    private LocalDate tripDate;

    @NotNull(message = "Customer is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @NotNull(message = "Ownership type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "ownership_type", nullable = false, length = 20)
    private TripOwnershipType ownershipType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle; // set when ownershipType = OWN

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "truck_id")
    private Truck truck; // set when ownershipType = NETWORK

    @NotBlank(message = "Origin is required")
    @Size(max = 150)
    @Column(name = "origin", nullable = false, length = 150)
    private String origin;

    @NotBlank(message = "Destination is required")
    @Size(max = 150)
    @Column(name = "destination", nullable = false, length = 150)
    private String destination;

    @Positive(message = "Distance must be greater than zero")
    @Column(name = "distance_km")
    private Integer distanceKm;

    @NotNull(message = "Rate charged is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Rate charged cannot be negative")
    @Column(name = "base_rate_charged", nullable = false, precision = 12, scale = 2)
    private BigDecimal baseRateCharged;

    @NotNull(message = "Rate paid is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Rate paid cannot be negative")
    @Column(name = "base_rate_paid", nullable = false, precision = 12, scale = 2)
    private BigDecimal baseRatePaid;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TripStatus status = TripStatus.DRAFT;

    @Size(max = 300)
    @Column(name = "cancellation_reason", length = 300)
    private String cancellationReason;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "created_by", nullable = false, updatable = false)
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    private User updatedBy;

    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TripChargeItem> chargeItems = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}