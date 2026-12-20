package org.vc.perfumestoreproject.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.vc.perfumestoreproject.enums.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "Invoice", schema = "Sales")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "INVOICEID")
    private Long id;

    @Column(name = "INVOICENUMBER", nullable = false, unique = true)
    private String invoiceNumber;

    @Column(name = "SUBTOTAL", nullable = false)
    private BigDecimal subtotal;

    @Column(name = "TAXAMOUNT", nullable = false)
    private BigDecimal taxAmount;

    @Column(name = "GRANDTOTAL", nullable = false)
    private BigDecimal grandTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "INVOICESTATUS", nullable = false)
    private InvoiceStatus status; // ISSUED, PAID, VOID

    @Column(name = "ISSUEDAT", insertable = false, updatable = false)
    private LocalDateTime issuedAt;

    @Column(name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "orderId", nullable = false, unique = true)
    private Order order;
}
