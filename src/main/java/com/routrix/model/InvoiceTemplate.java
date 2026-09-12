package com.routrix.model;

import com.routrix.enums.PageSize;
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
@Table(name = "invoice_templates")
@EntityListeners(AuditingEntityListener.class)
public class InvoiceTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "Template name is required")
    @Size(max = 100)
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer; // null = default/global template

    @NotBlank(message = "Letterhead configuration is required")
    @Lob
    @Column(name = "letterhead_json", nullable = false)
    private String letterheadJson;

    @NotBlank(message = "Visible-columns configuration is required")
    @Lob
    @Column(name = "visible_columns_json", nullable = false)
    private String visibleColumnsJson;

    @Size(max = 200)
    @Column(name = "payment_terms_text", length = 200)
    private String paymentTermsText;

    @Size(max = 300)
    @Column(name = "footer_text", length = 300)
    private String footerText;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "page_size", nullable = false, length = 10)
    private PageSize pageSize = PageSize.A4;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}