package com.routrix.repository;

import com.routrix.model.InvoiceLineSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InvoiceLineSnapshotRepository extends JpaRepository<InvoiceLineSnapshot, UUID> {

    List<InvoiceLineSnapshot> findByInvoiceIdOrderBySlNoAsc(UUID invoiceId);
}