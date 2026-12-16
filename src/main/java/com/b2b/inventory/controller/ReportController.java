package com.b2b.inventory.controller;

import com.b2b.inventory.model.Payment;
import com.b2b.inventory.model.Product;
import com.b2b.inventory.repository.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;
    private final RetailerRepository retailerRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;

    public ReportController(
            ProductRepository productRepository,
            SupplierRepository supplierRepository,
            RetailerRepository retailerRepository,
            InventoryRepository inventoryRepository,
            OrderRepository orderRepository,
            PaymentRepository paymentRepository) {
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
        this.retailerRepository = retailerRepository;
        this.inventoryRepository = inventoryRepository;
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping("/summary")
    public Map<String, Object> getSummaryReport() {
        Map<String, Product> productMap = productRepository.findAll().stream()
                .collect(Collectors.toMap(Product::getProductId, p -> p));

        List<Map<String, Object>> availableStock = inventoryRepository.findAll().stream()
                .map(inv -> {
                    Product p = productMap.get(inv.getProductId());
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("productId", inv.getProductId());
                    row.put("productName", p != null ? p.getProductName() : "Unknown Product");
                    row.put("category", p != null ? p.getCategory() : "-");
                    row.put("quantity", inv.getQuantity());
                    return row;
                })
                .collect(Collectors.toList());

        List<Payment> payments = paymentRepository.findAll();
        double totalCollected = payments.stream()
                .filter(p -> "Completed".equalsIgnoreCase(p.getPaymentStatus()) || "Paid".equalsIgnoreCase(p.getPaymentStatus()))
                .mapToDouble(p -> p.getAmount() != null ? p.getAmount() : 0.0)
                .sum();

        double totalPendingPayments = payments.stream()
                .filter(p -> "Pending".equalsIgnoreCase(p.getPaymentStatus()))
                .mapToDouble(p -> p.getAmount() != null ? p.getAmount() : 0.0)
                .sum();

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalProducts", productRepository.count());
        summary.put("totalSuppliers", supplierRepository.count());
        summary.put("totalRetailers", retailerRepository.count());
        summary.put("totalOrders", orderRepository.count());
        summary.put("totalCollected", totalCollected);
        summary.put("totalPendingPayments", totalPendingPayments);
        summary.put("availableStock", availableStock);
        summary.put("payments", payments);
        return summary;
    }
}
