package org.vc.perfumestoreproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vc.perfumestoreproject.entity.Vendor;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */
public interface VendorRepository extends JpaRepository<Vendor, Long> {
    boolean existsByEmail(String email);
    boolean existsByName(String name);
}
