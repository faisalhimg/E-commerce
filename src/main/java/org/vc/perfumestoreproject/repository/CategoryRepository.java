package org.vc.perfumestoreproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vc.perfumestoreproject.entity.Category;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim Digital
 * @email faisalhimg@gmail.com
 * @since 2026-12-11
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
