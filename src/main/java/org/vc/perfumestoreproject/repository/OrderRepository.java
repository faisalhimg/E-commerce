package org.vc.perfumestoreproject.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.vc.perfumestoreproject.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
