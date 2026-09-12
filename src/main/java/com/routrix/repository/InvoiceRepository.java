package com.routrix.repository;

import com.routrix.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InvoiceRepository extends JpaRepository<Invoice, UUID> {

    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

    // customer statement / ledger view — chronological, oldest first
    List<Invoice> findByCustomerIdOrderByInvoiceDateAsc(UUID customerId);

    // most recent invoice for a customer — this IS how openingBalance gets sourced
    // when generating the next invoice; see InvoiceService note below
    Optional<Invoice> findFirstByCustomerIdOrderByInvoiceDateDesc(UUID customerId);

    // sum of every invoice ever raised to a customer — half of the balance formula
    @Query("SELECT COALESCE(SUM(i.grandTotal), 0) FROM Invoice i WHERE i.customer.id = :customerId")
    BigDecimal sumGrandTotalByCustomerId(@Param("customerId") UUID customerId);
}