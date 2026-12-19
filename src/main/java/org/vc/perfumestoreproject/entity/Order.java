package org.vc.perfumestoreproject.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @Column( name = "TOTALAMOUNT")
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column( name = "ORDERSTATUS", insertable = false)
    private OrderStatus status;

    @Column ( name = "ORDERDATE", insertable = false, updatable = false)
    private LocalDateTime date;

    @Column (name = "UPDATEDON", insertable = false, updatable = false)
    private LocalDateTime update;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn ( name = "USERID", nullable = false)
    private User user;

    //Owing side
    @JsonManagedReference //For jackson to accept it without causing infinite JSON loop on the response.
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<OrderItem> items = new ArrayList<>();

    //Add items to list method
    public void addItem(OrderItem item){
        items.add(item);
        item.setOrder(this);
    }

    //Remove item from list
    public void removeItem(OrderItem item){
        items.remove(item);
    }

    //Constructor overloading with no id
     public Order(BigDecimal totalAmount, OrderStatus status, User user) {
        this.totalAmount = totalAmount;
        this.status = status;
        this.user = user;
    }
}
