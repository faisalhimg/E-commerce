package org.vc.perfumestoreproject.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.vc.perfumestoreproject.entity.VendorInvoice;

import java.util.List;
import java.util.Optional;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */
public interface VendorInvoiceRepository extends JpaRepository<VendorInvoice, Long> {
    @EntityGraph(attributePaths = {"vendor", "items", "items.product", "items.product.category"})
    Optional<VendorInvoice> findWithItemsById(Long id);



    @Override
    @EntityGraph(attributePaths = {"vendor", "items", "items.product", "items.product.category"})
    List<VendorInvoice> findAll();
}

