package org.vc.perfumestoreproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vc.perfumestoreproject.entity.Category;


@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
