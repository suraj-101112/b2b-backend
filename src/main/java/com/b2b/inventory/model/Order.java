package com.b2b.inventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderId;

    @NotNull(message = "Retailer ID is required")
    @Column(name = "retailer_id", nullable = false)
    private Long retailerId;

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    @PositiveOrZero(message = "Total amount must be zero or positive")
    @Column(name = "total_amount", nullable = false)
    private Double totalAmount = 0.0;

    @Column(name = "order_status", nullable = false, length = 50)
    private String orderStatus = "Pending";

    public Order() {}

    public Order(Long retailerId, Double totalAmount, String orderStatus) {
        this.retailerId = retailerId;
        this.totalAmount = totalAmount;
        this.orderStatus = (orderStatus == null || orderStatus.isBlank()) ? "Pending" : orderStatus;
        this.orderDate = LocalDateTime.now();
    }

    @PrePersist
    public void onCreate() {
        if (this.orderDate == null) {
            this.orderDate = LocalDateTime.now();
        }
        if (this.orderStatus == null || this.orderStatus.isBlank()) {
            this.orderStatus = "Pending";
        }
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Long getRetailerId() { return retailerId; }
    public void setRetailerId(Long retailerId) { this.retailerId = retailerId; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
}
