package org.vc.perfumestoreproject.entity;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "INVOICEITEM", schema = "PURCHASING")
public class VendorInvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "INVOICEITEMID")
    private Long id;

    @Positive(message = "Quantity must be greater than 0")
    @Column(name = "QUANTITY", nullable = false)
    private int quantity;

    @PositiveOrZero(message = "Unit cost cannot be negative")
    @Column(name = "UNITCOST", nullable = false)
    private BigDecimal unitCost;

    @Column(name = "LINETOTAL", insertable = false, updatable = false)
    private BigDecimal lineTotal;

    @Column(name = "CREATEDAT", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @JsonBackReference("vendor-invoice-items")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "INVOICEID", nullable = false)
    private VendorInvoice invoice;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUCTID", nullable = false)
    private Product product;

    public VendorInvoiceItem(int quantity, BigDecimal unitCost, VendorInvoice invoice, Product product) {
        this.quantity = quantity;
        this.unitCost = unitCost;
        this.invoice = invoice;
        this.product = product;
    }
}
