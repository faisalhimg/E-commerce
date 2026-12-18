package org.vc.perfumestoreproject.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "Address", schema = "Auth")
public class Address {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column( name = "ADDRESSID")
    private Long id;

    @Column( name = "STREET")
    private String street;

    @Column (name = "CITY")
    private String city;

    @Column (name = "PROVINCE")
    private String province;

    @Column (name = "POSTALCODE")
    private String postalCode;

    @Column (name = "COUNTRY")
    private String country;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "USERID")
    private User user;

    //Overloaded Constructor with no ID
    public Address(String street, String city, String province, String postalCode, String country, User user) {
        this.street = street;
        this.city = city;
        this.province = province;
        this.postalCode = postalCode;
        this.country = country;
        this.user = user;
    }
}
