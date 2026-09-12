package com.routrix.model;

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
@Table(name = "customers")
@EntityListeners(AuditingEntityListener.class)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "Customer name is required")
    @Size(max = 150)
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Pattern(regexp = RegexPatterns.INDIAN_MOBILE,
            message = "Contact phone must be a valid 10-digit Indian mobile number")
    @Column(name = "contact_phone", length = 10)
    private String contactPhone;

    @NotBlank(message = "Address is required")
    @Size(max = 300)
    @Column(name = "address", nullable = false, length = 300)
    private String address;

    @Pattern(regexp = RegexPatterns.GSTIN,
            message = "GSTIN must be a valid 15-character GST identification number")
    @Column(name = "gstin", length = 15)
    private String gstin;

    @NotNull
    @Min(value = 0, message = "Credit period cannot be negative")
    @Max(value = 180, message = "Credit periods beyond 180 days need Owner sign-off outside the system")
    @Column(name = "credit_period_days", nullable = false)
    private Integer creditPeriodDays = 30;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}