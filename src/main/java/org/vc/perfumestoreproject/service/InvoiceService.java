package org.vc.perfumestoreproject.service;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.vc.perfumestoreproject.dto.OrderBillDTO;
import org.vc.perfumestoreproject.enums.InvoiceStatus;
import org.vc.perfumestoreproject.enums.PaymentStatus;
import org.vc.perfumestoreproject.entity.*;
import org.vc.perfumestoreproject.repository.InvoiceRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;
import java.util.List;

@Service
public class InvoiceService {

    // Quebec combined GST (5%) + QST (9.975%) = 14.975% (set to BigDecimal.ZERO if tax-inclusive)
    private static final BigDecimal TAX_RATE = new BigDecimal("0.14975");

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    // Called automatically when an Order becomes PAID
    @Transactional
    public void generateInvoiceForOrder(Order order) {
        // Prevent duplicate invoices if already generated
        if (invoiceRepository.existsByOrderId(order.getId())) {
            invoiceRepository.findByOrderId(order.getId()).orElseThrow();
            return;
        }

        BigDecimal subtotal = order.getTotalAmount();
        BigDecimal taxAmount = subtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal grandTotal = subtotal.add(taxAmount);

        // Format: INV-2026-0001 (padded using orderId so it is always unique)
        String invoiceNumber = String.format("INV-%d-%04d", Year.now().getValue(), order.getId());

        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber(invoiceNumber);
        invoice.setSubtotal(subtotal);
        invoice.setTaxAmount(taxAmount);
        invoice.setGrandTotal(grandTotal);
        invoice.setStatus(InvoiceStatus.PAID);
        invoice.setOrder(order);

        invoiceRepository.save(invoice);
    }

    // Fetch printable bill DTO for GET /api/orders/{orderId}/invoice
    @Transactional(readOnly = true)
    public OrderBillDTO getOrderBill(Long orderId) {
        Invoice invoice = invoiceRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("No invoice found for order: " + orderId));

        Order order = invoice.getOrder();
        User user = order.getUser();

        List<OrderBillDTO.BillItemDTO> billItems = order.getItems().stream()
                .map(item -> new OrderBillDTO.BillItemDTO(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getLineTotal()
                ))
                .toList();

        List<OrderBillDTO.BillPaymentDTO> billPayments = order.getPayments().stream()
                .filter(p -> p.getPaymentStatus() == PaymentStatus.APPROVED)
                .map(p -> new OrderBillDTO.BillPaymentDTO(
                        p.getPaymentMethod().name(),
                        p.getAmount(),
                        p.getPaymentStatus().name()
                ))
                .toList();

        return new OrderBillDTO(
                invoice.getInvoiceNumber(),
                invoice.getIssuedAt(),
                user.getFirstName() + " " + user.getLastName(),
                user.getEmail(),
                billItems,
                invoice.getSubtotal(),
                invoice.getTaxAmount(),
                invoice.getGrandTotal(),
                billPayments,
                invoice.getStatus().name()
        );
    }
}
