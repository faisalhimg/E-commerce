package org.vc.perfumestoreproject.entity;


import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "Category", schema = "Product")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column ( name = "CATEGORYID")
    private Long id;

    @Column( name = "NAME")
    private String name;

    @Column ( name = "DESCRIPTION")
    private String description;

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }
}
