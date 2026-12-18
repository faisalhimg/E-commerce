package org.vc.perfumestoreproject.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "ORDERITEM", schema = "SALES")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDERITEMID")
    private Long id;

    @Positive(message = "Quantity cannot be negative")
    @Column(name = "QUANTITY")
    private int quantity;

    @Positive(message = "Price cannot be negative")
    @Column(name = "UNITPRICE")
    private BigDecimal unitPrice;

    @NotNull(message = "Order id is required.")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ORDERID")
    private Order order;

    @NotNull(message = "Product id is required.")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PRODUCTID")
    private Product product;

    @Column(name = "LINETOTAL", insertable = false, updatable = false)
    private BigDecimal lineTotal;

    @Column(name = "CREATEDAT", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime updatedAt;


    public OrderItem(int quantity, BigDecimal unitPrice, Order order, Product product, BigDecimal lineTotal, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.order = order;
        this.product = product;
        this.lineTotal = lineTotal;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
