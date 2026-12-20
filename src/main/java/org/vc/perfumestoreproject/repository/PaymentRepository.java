package org.vc.perfumestoreproject.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.vc.perfumestoreproject.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
