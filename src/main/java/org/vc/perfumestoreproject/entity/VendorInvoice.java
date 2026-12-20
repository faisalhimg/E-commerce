package org.vc.perfumestoreproject.entity;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.vc.perfumestoreproject.enums.VendorInvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "INVOICE", schema = "PURCHASING")
public class VendorInvoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "INVOICEID")
    private Long id;

    @Column(name = "INVOICENUMBER", nullable = false, unique = true)
    private String invoiceNumber;

    @Column(name = "TOTALAMOUNT", nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "INVOICESTATUS", nullable = false)
    private VendorInvoiceStatus status;

    @Column(name = "INVOICEDATE", insertable = false, updatable = false)
    private LocalDateTime invoiceDate;

    @Column(name = "DUEDATE")
    private LocalDateTime dueDate;

    @Column(name = "CREATEDAT", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "VENDORID", nullable = false)
    private Vendor vendor;

    @JsonManagedReference("vendor-invoice-items")
    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<VendorInvoiceItem> items = new ArrayList<>();
}

