package com.b2b.inventory.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "retailers")
public class Retailer {

    @Id
    private String retailerId;

    @NotBlank(message = "Retailer name is required")
    private String retailerName;

    @NotBlank(message = "Shop name is required")
    private String shopName;

    private String phone;

    private String email;

    private String address;

    public Retailer() {}

    public Retailer(String retailerName, String shopName, String phone, String email, String address) {
        this.retailerName = retailerName;
        this.shopName = shopName;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public String getRetailerId() { return retailerId; }
    public void setRetailerId(String retailerId) { this.retailerId = retailerId; }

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
