package com.b2b.inventory.controller;

import com.b2b.inventory.model.Order;
import com.b2b.inventory.model.Retailer;
import com.b2b.inventory.repository.OrderRepository;
import com.b2b.inventory.repository.RetailerRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final RetailerRepository retailerRepository;

    public OrderController(OrderRepository orderRepository, RetailerRepository retailerRepository) {
        this.orderRepository = orderRepository;
        this.retailerRepository = retailerRepository;
    }

    @GetMapping
    public List<Map<String, Object>> getAllOrders() {
        Map<String, Retailer> retailerMap = retailerRepository.findAll().stream()
                .collect(Collectors.toMap(Retailer::getRetailerId, r -> r));

        return orderRepository.findAll().stream().map(order -> {
            Retailer retailer = retailerMap.get(order.getRetailerId());
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("orderId", order.getOrderId());
            row.put("retailerId", order.getRetailerId());
            row.put("retailerName", retailer != null ? retailer.getRetailerName() : "Unknown");
            row.put("shopName", retailer != null ? retailer.getShopName() : "-");
            row.put("orderDate", order.getOrderDate());
            row.put("totalAmount", order.getTotalAmount());
            row.put("orderStatus", order.getOrderStatus());
            return row;
        }).collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@Valid @RequestBody Order order) {
        order.setOrderId(null);
        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDateTime.now());
        }
        if (order.getOrderStatus() == null || order.getOrderStatus().isBlank()) {
            order.setOrderStatus("Pending");
        }
        return orderRepository.save(order);
    }

    @PatchMapping("/{id}/status")
    public Order updateOrderStatus(@PathVariable String id, @RequestBody Map<String, String> payload) {
        String status = payload.getOrDefault("orderStatus", "").trim();
        if (status.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "orderStatus is required");
        }
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order ID not found"));
        existing.setOrderStatus(status);
        return orderRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable String id) {
        if (!orderRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order ID not found");
        }
        orderRepository.deleteById(id);
    }
}
