package com.routrix.model;

import com.routrix.enums.InvoiceStatus;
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
@Table(name = "invoices", uniqueConstraints = {
        @UniqueConstraint(name = "uk_invoices_number", columnNames = "invoice_number")
})
@EntityListeners(AuditingEntityListener.class)
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "Invoice number is required")
    @Size(max = 30)
    @Column(name = "invoice_number", nullable = false, length = 30, unique = true)
    private String invoiceNumber;

    @NotNull(message = "Customer is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @NotNull(message = "Billing period start is required")
    @Column(name = "billing_period_start", nullable = false)
    private LocalDate billingPeriodStart;

    @NotNull(message = "Billing period end is required")
    @Column(name = "billing_period_end", nullable = false)
    private LocalDate billingPeriodEnd;

    @NotNull(message = "Invoice date is required")
    @Column(name = "invoice_date", nullable = false)
    private LocalDate invoiceDate;

    @Column(name = "gst_applicable", nullable = false)
    private boolean gstApplicable = false;

    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "gst_amount", precision = 12, scale = 2)
    private BigDecimal gstAmount;

    @NotNull(message = "Grand total is required")
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "grand_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal grandTotal;

    /**
     * Snapshot of whatever the customer already owed, taken at the moment this
     * invoice was generated — BEFORE this period's charges are added.
     * Frozen at generation time so a later payment never rewrites a past invoice's numbers.
     */
    @NotNull(message = "Opening balance is required")
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "opening_balance", nullable = false, precision = 12, scale = 2)
    private BigDecimal openingBalance = BigDecimal.ZERO;

    /**
     * What the customer is actually asked to pay against THIS invoice: openingBalance + grandTotal.
     * This is the number that goes on the printed bill as "Total Payable", not grandTotal alone.
     */
    @NotNull(message = "Total due is required")
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "total_due", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalDue;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private InvoiceStatus status = InvoiceStatus.DRAFT;

    @Column(name = "pdf_file_ref")
    private String pdfFileRef;

    @NotNull(message = "Created-by user is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "created_by", nullable = false, updatable = false)
    private User createdBy;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceLineSnapshot> lines = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}