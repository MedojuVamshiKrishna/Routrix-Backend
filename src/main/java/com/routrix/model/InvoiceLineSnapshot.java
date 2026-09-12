package com.routrix.model;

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
@Table(name = "invoice_line_snapshot")
@EntityListeners(AuditingEntityListener.class)
public class InvoiceLineSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotNull(message = "Invoice is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id")
    private Trip trip; // null for a purely ad-hoc line

    @NotNull(message = "Serial number is required")
    @Positive
    @Column(name = "sl_no", nullable = false)
    private Integer slNo;

    @NotNull(message = "Line date is required")
    @Column(name = "line_date", nullable = false)
    private LocalDate lineDate;

    @NotBlank(message = "Vehicle number is required")
    @Size(max = 20)
    @Column(name = "vehicle_no", nullable = false, length = 20)
    private String vehicleNo;

    @NotBlank(message = "Route is required")
    @Size(max = 200)
    @Column(name = "route", nullable = false, length = 200)
    private String route;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Lob
    @Column(name = "detail_lines_json")
    private String detailLinesJson;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}