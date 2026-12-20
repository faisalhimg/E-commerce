package org.vc.perfumestoreproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vc.perfumestoreproject.entity.Category;
import org.vc.perfumestoreproject.entity.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByCategory(Category category);
}
