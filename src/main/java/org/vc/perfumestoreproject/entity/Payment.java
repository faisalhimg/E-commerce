package org.vc.perfumestoreproject.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.vc.perfumestoreproject.emuns.PaymentMethod;
import org.vc.perfumestoreproject.emuns.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table( name = "Payment", schema = "Sales")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAYMENTID")
    private Long id;

    @Positive(message = "Total amount cannot be negative")
    @Column(name = "PAYMENTAMOUNT")
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAYMENTMETHOD")
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAYMENTSTATUS")
    private PaymentStatus paymentStatus;

    @Column(name = "CREATEDAT", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @JsonBackReference("order-payments")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ORDERID", nullable = false)
    private Order order;

    public Payment(BigDecimal amount,
                   PaymentMethod paymentMethod,
                   PaymentStatus paymentStatus,
                   Order order) {
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.order = order;
    }
}
