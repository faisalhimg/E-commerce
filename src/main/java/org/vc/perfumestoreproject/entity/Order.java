package org.vc.perfumestoreproject.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.vc.perfumestoreproject.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table (name = "[Order]", schema = "Sales")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column( name = "ORDERID")
    private Long id;

    @Positive(message = "Total amount cannot be negative")
    @Column( name = "TOTALAMOUNT")
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column( name = "ORDERSTATUS", insertable = false)
    private OrderStatus status;

    @Column ( name = "CREATEDAT", insertable = false, updatable = false)
    private LocalDateTime date;

    @Column (name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime update;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn ( name = "USERID", nullable = false)
    private User user;

    //Owing side
    @JsonManagedReference("order-items") //For jackson to accept it without causing infinite JSON loop on the response.
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<OrderItem> items = new ArrayList<>();

    //Owing side of payment
    @JsonIgnore
    @JsonManagedReference("order-payments")
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Payment> payments = new ArrayList<>();


//When using constructor these helper methods will not be used
    //Add items to list method
    public void addItem(OrderItem item){
        items.add(item);
        item.setOrder(this);
    }

    //Remove item from list
    public void removeItem(OrderItem item){
        items.remove(item);
    }

    //Add Payment to list
    public void addPayment(Payment payment){
        payments.add(payment);
        payment.setOrder(this);
    }

    //Remove payment from list
    public void removePayment(Payment payment){
        payments.remove(payment);
        payment.setOrder(null);
    }

    //Constructor overloading with no id
     public Order(User user, BigDecimal totalAmount, OrderStatus status) {
        this.totalAmount = totalAmount;
        this.status = status;
        this.user = user;
    }
}
