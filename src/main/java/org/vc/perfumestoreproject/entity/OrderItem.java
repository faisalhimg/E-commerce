package org.vc.perfumestoreproject.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@NoArgsConstructor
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

    @JsonBackReference //For jackson to accept it without causing infinite JSON loop on the response.
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ORDERID", nullable = false)
    private Order order;

    @NotNull(message = "Product id is required.")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PRODUCTID")
    private Product product;

    //Do not insert into lineTotal because it will be handled by database
    @Column(name = "LINETOTAL", insertable = false, updatable = false)
    private BigDecimal lineTotal;

    @Column(name = "CREATEDAT", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime updatedAt;


    public OrderItem(int quantity, BigDecimal unitPrice, Order order, Product product, BigDecimal lineTotal) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.order = order;
        this.product = product;
        this.lineTotal = lineTotal;
    }
}
