package org.vc.perfumestoreproject.dto;

import org.vc.perfumestoreproject.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

//Use dto for returning nested json or add EntityGraph to repository to override the method findAll
public record OrderSummaryDTO(
        Long id,
        String userLastName,
        String userFirstName,
        List<OrderItemSummaryDTO> items,
        BigDecimal totalAmount,
        OrderStatus status,
        LocalDateTime date) {
    public record OrderItemSummaryDTO(
            String productName,
            BigDecimal productPrice,
            int productQuantity,
            BigDecimal lineTotal
    ){}
}

