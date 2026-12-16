package com.b2b.inventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "retailers")
public class Retailer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "retailer_id")
    private Long retailerId;

    @NotBlank(message = "Retailer name is required")
    @Column(name = "retailer_name", nullable = false, length = 150)
    private String retailerName;

    @NotBlank(message = "Shop name is required")
    @Column(name = "shop_name", nullable = false, length = 150)
    private String shopName;

    @Column(name = "phone", length = 30)
    private String phone;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "address", length = 300)
    private String address;

    public Retailer() {}

    public Retailer(String retailerName, String shopName, String phone, String email, String address) {
        this.retailerName = retailerName;
        this.shopName = shopName;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public Long getRetailerId() { return retailerId; }
    public void setRetailerId(Long retailerId) { this.retailerId = retailerId; }

    public String getRetailerName() { return retailerName; }
    public void setRetailerName(String retailerName) { this.retailerName = retailerName; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
