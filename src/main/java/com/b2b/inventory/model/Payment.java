package com.b2b.inventory.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "payments")
public class Payment {

    @Id
    private String paymentId;

    @NotNull(message = "Order ID is required")
    private String orderId;

    private LocalDateTime paymentDate;

    @PositiveOrZero(message = "Amount must be zero or positive")
    private Double amount = 0.0;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;

    private String paymentStatus = "Pending";

    public Payment() {
        this.paymentDate = LocalDateTime.now();
        this.paymentStatus = "Pending";
    }

    public Payment(String orderId, Double amount, String paymentMethod, String paymentStatus) {
        this.orderId = orderId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = (paymentStatus == null || paymentStatus.isBlank()) ? "Pending" : paymentStatus;
        this.paymentDate = LocalDateTime.now();
    }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public LocalDateTime getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
}
