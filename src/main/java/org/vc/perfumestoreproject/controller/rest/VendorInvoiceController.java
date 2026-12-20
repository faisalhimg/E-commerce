package org.vc.perfumestoreproject.controller.rest;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vc.perfumestoreproject.dto.VendorInvoiceSummaryDTO;
import org.vc.perfumestoreproject.enums.VendorInvoiceStatus;
import org.vc.perfumestoreproject.entity.VendorInvoice;
import org.vc.perfumestoreproject.service.VendorInvoiceService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VendorInvoiceController {

    private final VendorInvoiceService invoiceService;

    public VendorInvoiceController(VendorInvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostMapping("/vendors/{vendorId}/invoices")
    public ResponseEntity<VendorInvoice> createInvoice(
            @PathVariable Long vendorId,
            @RequestBody VendorInvoice invoice) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(invoiceService.createInvoice(vendorId, invoice));
    }

    @GetMapping("/vendors/invoices")
    public ResponseEntity<List<VendorInvoiceSummaryDTO>> getAllInvoices() {
        return ResponseEntity.ok(invoiceService.getAllInvoices());
    }

    @GetMapping("/vendors/invoices/all")
    public ResponseEntity<List<VendorInvoice>> getAllInvoices1() {
        return ResponseEntity.ok(invoiceService.getAllInvoices1());
    }

    @GetMapping("/vendors/invoices/{invoiceId}")
    public ResponseEntity<VendorInvoice> getInvoiceById(@PathVariable Long invoiceId) {
        return ResponseEntity.ok(invoiceService.getInvoiceById(invoiceId));
    }

    @PutMapping("/invoices/{invoiceId}/status")
    public ResponseEntity<VendorInvoice> updateInvoiceStatus(
            @PathVariable Long invoiceId,
            @RequestParam VendorInvoiceStatus status) {
        return ResponseEntity.ok(invoiceService.updateInvoiceStatus(invoiceId, status));
    }
}

