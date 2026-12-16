package com.b2b.inventory.controller;

import com.b2b.inventory.model.Inventory;
import com.b2b.inventory.model.Product;
import com.b2b.inventory.repository.InventoryRepository;
import com.b2b.inventory.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    public InventoryController(InventoryRepository inventoryRepository, ProductRepository productRepository) {
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Map<String, Object>> getAllInventory() {
        Map<String, Product> productMap = productRepository.findAll().stream()
                .collect(Collectors.toMap(Product::getProductId, p -> p));

        return inventoryRepository.findAll().stream().map(inv -> {
            Product product = productMap.get(inv.getProductId());
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("inventoryId", inv.getInventoryId());
            row.put("productId", inv.getProductId());
            row.put("productName", product != null ? product.getProductName() : "Unknown Product");
            row.put("category", product != null ? product.getCategory() : "-");
            row.put("quantity", inv.getQuantity());
            row.put("lastUpdated", inv.getLastUpdated());
            return row;
        }).collect(Collectors.toList());
    }

    @PostMapping("/add-stock")
    public Inventory addStock(@RequestBody Map<String, Object> payload) {
        String productId = toStringVal(payload.get("productId"));
        Integer quantityToAdd = toInt(payload.get("quantity"));

        if (productId == null || quantityToAdd == null || quantityToAdd < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Valid productId and non-negative quantity are required");
        }
        if (!productRepository.existsById(productId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product ID not found");
        }

        Inventory inv = inventoryRepository.findByProductId(productId)
                .orElseGet(() -> new Inventory(productId, 0));
        inv.setQuantity(inv.getQuantity() + quantityToAdd);
        return inventoryRepository.save(inv);
    }

    @PutMapping("/{productId}")
    public Inventory updateStock(@PathVariable String productId, @RequestBody Map<String, Object> payload) {
        Integer newQuantity = toInt(payload.get("quantity"));
        if (newQuantity == null || newQuantity < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Non-negative quantity is required");
        }

        Inventory inv = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product ID not found in inventory"));
        inv.setQuantity(newQuantity);
        return inventoryRepository.save(inv);
    }

    @DeleteMapping("/{inventoryId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteInventory(@PathVariable String inventoryId) {
        if (!inventoryRepository.existsById(inventoryId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inventory ID not found");
        }
        inventoryRepository.deleteById(inventoryId);
    }

    private String toStringVal(Object val) {
        if (val == null) return null;
        String s = val.toString().trim();
        return s.isEmpty() ? null : s;
    }

    private Integer toInt(Object val) {
        if (val == null) return null;
        return Integer.valueOf(val.toString());
    }
}
