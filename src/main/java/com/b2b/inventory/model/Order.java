package com.b2b.inventory.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "orders")
public class Order {

    @Id
    private String orderId;

    @NotNull(message = "Retailer ID is required")
    private String retailerId;

    private LocalDateTime orderDate;

    @PositiveOrZero(message = "Total amount must be zero or positive")
    private Double totalAmount = 0.0;

    private String orderStatus = "Pending";

    public Order() {
        this.orderDate = LocalDateTime.now();
        this.orderStatus = "Pending";
    }

    public Order(String retailerId, Double totalAmount, String orderStatus) {
        this.retailerId = retailerId;
        this.totalAmount = totalAmount;
        this.orderStatus = (orderStatus == null || orderStatus.isBlank()) ? "Pending" : orderStatus;
        this.orderDate = LocalDateTime.now();
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getRetailerId() { return retailerId; }
    public void setRetailerId(String retailerId) { this.retailerId = retailerId; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
}
