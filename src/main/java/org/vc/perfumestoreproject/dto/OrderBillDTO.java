package org.vc.perfumestoreproject.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */
public record OrderBillDTO(
        String invoiceNumber,
        LocalDateTime issuedAt,
        String customerName,
        String customerEmail,
        List<BillItemDTO> items,
        BigDecimal subtotal,
        BigDecimal taxAmount,
        BigDecimal grandTotal,
        List<BillPaymentDTO> payments,
        String status
) {
    public record BillItemDTO(String productName, int quantity, BigDecimal unitPrice, BigDecimal lineTotal) {}
    public record BillPaymentDTO(String paymentMethod, BigDecimal amount, String paymentStatus) {}
}

