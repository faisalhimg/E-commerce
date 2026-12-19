package org.vc.perfumestoreproject.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;



@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table( name = "Product", schema = "Product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PRODUCTID")
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column ( name = "DESCRIPTION")
    private String description;

    @Column ( name = "PRICE")
    private BigDecimal price;

    @Column ( name = "STOCKQTY")
    private int stockQuantity;

    @Column( name = "CREATEDAT",  insertable = false, updatable = false)
    private LocalDateTime createdAt;

//    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "CATEGORYID")
    private Category category;

    public Product(String name, String description, BigDecimal price, int stockQuantity, LocalDateTime createdAt, Category category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.createdAt = createdAt;
        this.category = category;
    }
}
