package com.routrix.model;

import com.routrix.enums.ChargeSide;
import com.routrix.enums.ChargeType;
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
@Table(name = "trip_charge_items")
@EntityListeners(AuditingEntityListener.class)
public class TripChargeItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id")
    private Trip trip;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer; // set only for ad-hoc charges not tied to a trip

    @NotNull(message = "Charge date is required")
    @Column(name = "charge_date", nullable = false)
    private LocalDate chargeDate;

    @NotNull(message = "Charge type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "charge_type", nullable = false, length = 30)
    private ChargeType chargeType;

    @Size(max = 300)
    @Column(name = "description", length = 300)
    private String description;

    @Positive(message = "Unit count must be greater than zero when present")
    @Column(name = "unit_count")
    private Integer unitCount;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Amount cannot be negative")
    @Column(name = "amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @NotNull(message = "Charge side is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "side", nullable = false, length = 20)
    private ChargeSide side;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}