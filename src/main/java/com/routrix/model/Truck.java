package com.routrix.model;

import com.routrix.enums.TruckStatus;
import com.routrix.model.validation.RegexPatterns;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "trucks", uniqueConstraints = {
        @UniqueConstraint(name = "uk_trucks_truck_number", columnNames = "truck_number")
})
@EntityListeners(AuditingEntityListener.class)
public class Truck {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "Truck number is required")
    @Pattern(regexp = RegexPatterns.VEHICLE_REG_NO,
            message = "Truck number must match a valid Indian format, e.g. AP28BT4412")
    @Column(name = "truck_number", nullable = false, length = 15, unique = true)
    private String truckNumber;

    @NotBlank(message = "Truck type is required")
    @Size(max = 50)
    @Column(name = "type", nullable = false, length = 50)
    private String type;

    @NotNull(message = "Vendor is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vendor_id", nullable = false)
    private Vendor vendor;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TruckStatus status = TruckStatus.ACTIVE;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}