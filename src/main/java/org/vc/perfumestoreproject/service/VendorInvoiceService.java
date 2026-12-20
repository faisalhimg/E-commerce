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
import org.vc.perfumestoreproject.dto.VendorInvoiceSummaryDTO;
import org.vc.perfumestoreproject.enums.VendorInvoiceStatus;
import org.vc.perfumestoreproject.entity.*;
import org.vc.perfumestoreproject.repository.ProductRepository;
import org.vc.perfumestoreproject.repository.VendorInvoiceRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class VendorInvoiceService {

    private final VendorInvoiceRepository invoiceRepository;
    private final VendorService vendorService;
    private final ProductRepository productRepository;

    public VendorInvoiceService(
            VendorInvoiceRepository invoiceRepository,
            VendorService vendorService,
            ProductRepository productRepository) {
        this.invoiceRepository = invoiceRepository;
        this.vendorService = vendorService;
        this.productRepository = productRepository;
    }

    // Create Supplier Invoice & Automatically Restock Products
    @Transactional
    public VendorInvoice createInvoice(Long vendorId, VendorInvoice incomingInvoice) {
        if (incomingInvoice.getItems() == null || incomingInvoice.getItems().isEmpty()) {
            throw new RuntimeException("Invoice must contain at least one item.");
        }

        Vendor vendor = vendorService.getVendorById(vendorId);

        VendorInvoice invoice = new VendorInvoice();
        invoice.setVendor(vendor);
        invoice.setInvoiceNumber(incomingInvoice.getInvoiceNumber());
        invoice.setDueDate(incomingInvoice.getDueDate());
        invoice.setStatus(VendorInvoiceStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;

        //Loop through invoiceItem list
        for (VendorInvoiceItem incomingItem : incomingInvoice.getItems()) {
            if (incomingItem.getProduct() == null || incomingItem.getProduct().getId() == null) {
                throw new RuntimeException("Product ID is required for each invoice item.");
            }
            //get productId and link product with vendor
            Long productId = incomingItem.getProduct().getId();
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found: " + productId));
            //get product quantity from product repo
            int quantity = incomingItem.getQuantity();
            if (quantity <= 0) {
                throw new RuntimeException("Quantity must be greater than 0.");
            }
            //get unitcost from product repo
            BigDecimal unitCost = incomingItem.getUnitCost();
            if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) < 0) {
                throw new RuntimeException("Valid unit cost is required.");
            }

            // Increase Product Stock with the new incoming product quantity
            product.setStockQuantity(product.getStockQuantity() + quantity);

            BigDecimal lineTotal = unitCost.multiply(BigDecimal.valueOf(quantity));
            VendorInvoiceItem item = new VendorInvoiceItem(quantity, unitCost, invoice, product);

            //Add invoiceItem to invoice.
            invoice.getItems().add(item);
            totalAmount = totalAmount.add(lineTotal);
        }
        //Set totalAmount
        invoice.setTotalAmount(totalAmount);
        return invoiceRepository.save(invoice);
    }

    @Transactional(readOnly = true)
    public List<VendorInvoice> getAllInvoices1() {
        return invoiceRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<VendorInvoiceSummaryDTO> getAllInvoices() {
        return invoiceRepository.findAll().stream()
                .map(invoice -> new VendorInvoiceSummaryDTO(
                        invoice.getId(),
                        invoice.getInvoiceNumber(),
                        invoice.getVendor().getName(),
                        invoice.getItems().stream()
                                .map(item -> new VendorInvoiceSummaryDTO.VendorInvoiceItemSummaryDTO(
                                        item.getProduct().getName(),
                                        item.getUnitCost(),
                                        item.getQuantity()
                                ))
                                .toList(),
                        invoice.getTotalAmount(),
                        invoice.getStatus(),
                        invoice.getInvoiceDate(),
                        invoice.getDueDate()
                ))
                .toList();
    }


    @Transactional(readOnly = true)
    public VendorInvoice getInvoiceById(Long id) {
        return invoiceRepository.findWithItemsById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found: " + id));
    }

    @Transactional
    public VendorInvoice updateInvoiceStatus(Long id, VendorInvoiceStatus newStatus) {
        VendorInvoice invoice = getInvoiceById(id);

        if (invoice.getStatus() == VendorInvoiceStatus.PAID || invoice.getStatus() == VendorInvoiceStatus.CANCELLED) {
            throw new RuntimeException("Cannot change status of a " + invoice.getStatus() + " invoice.");
        }

        // If cancelling a PENDING supplier invoice, subtract the restocked items back out
        if (newStatus == VendorInvoiceStatus.CANCELLED) {
            for (VendorInvoiceItem item : invoice.getItems()) {
                Product product = item.getProduct();
                if (product.getStockQuantity() < item.getQuantity()) {
                    throw new RuntimeException("Cannot cancel invoice: stock already sold for " + product.getName());
                }
                product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            }
        }

        invoice.setStatus(newStatus);
        return invoiceRepository.save(invoice);
    }
}

