package com.routrix.repository;

import com.routrix.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    // customer statement / ledger view — chronological, oldest first
    List<Payment> findByCustomerIdOrderByPaymentDateAsc(UUID customerId);

    // sum of every payment ever received from a customer — the other half
    // of the balance formula (see InvoiceRepository.sumGrandTotalByCustomerId)
    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.customer.id = :customerId")
    BigDecimal sumAmountByCustomerId(@Param("customerId") UUID customerId);
}