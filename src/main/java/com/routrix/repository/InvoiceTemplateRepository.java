package com.routrix.repository;

import com.routrix.model.InvoiceTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface InvoiceTemplateRepository extends JpaRepository<InvoiceTemplate, UUID> {

    // customer-specific override, if one exists
    Optional<InvoiceTemplate> findByCustomerId(UUID customerId);

    // the global default template (customer = null)
    Optional<InvoiceTemplate> findByCustomerIsNull();
}