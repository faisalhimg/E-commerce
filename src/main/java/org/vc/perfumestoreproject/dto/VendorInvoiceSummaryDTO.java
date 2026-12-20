package org.vc.perfumestoreproject.dto;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */

import org.vc.perfumestoreproject.enums.VendorInvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record VendorInvoiceSummaryDTO(
        Long id,
        String invoiceNumber,
        String vendorName,
        List<VendorInvoiceItemSummaryDTO> items,
        BigDecimal totalAmount,
        VendorInvoiceStatus status,
        LocalDateTime invoiceDate,
        LocalDateTime dueDate
) {
    public record VendorInvoiceItemSummaryDTO(
            String productName,
            BigDecimal unitCost,
            int quantity
    ) {}
}

