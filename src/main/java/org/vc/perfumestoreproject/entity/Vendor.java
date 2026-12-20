package org.vc.perfumestoreproject.entity;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "Vendor", schema = "Purchasing")
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VENDORID")
    private Long id;

    @NotBlank(message = "Vendor name is required")
    @Column(name = "NAME", nullable = false, unique = true)
    private String name;

    @Column(name = "CONTACTNAME")
    private String contactName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(name = "EMAIL", nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Phone is required")
    @Column(name = "PHONE", nullable = false)
    private String phone;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "CREATEDAT", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATEDAT", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @JsonIgnore
    @OneToMany(mappedBy = "vendor", fetch = FetchType.LAZY)
    private List<VendorInvoice> invoices = new ArrayList<>();

    public Vendor(String name, String contactName, String email, String phone, String address) {
        this.name = name;
        this.contactName = contactName;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }
}
