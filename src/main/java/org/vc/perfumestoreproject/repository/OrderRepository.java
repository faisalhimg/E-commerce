package org.vc.perfumestoreproject.repository;


import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.vc.perfumestoreproject.entity.Order;
import org.vc.perfumestoreproject.entity.Payment;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @EntityGraph (attributePaths = {"items", "items.product.category"})
    Optional<Order> findWithItemsById(Long id);

    @Override
    @EntityGraph(attributePaths = {"user", "items", "items.product", "items.product.category","payments"})
    List<Order> findAll();

}
