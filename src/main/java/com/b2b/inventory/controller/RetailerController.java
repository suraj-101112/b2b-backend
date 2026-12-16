package com.b2b.inventory.controller;

import com.b2b.inventory.model.Retailer;
import com.b2b.inventory.repository.RetailerRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/retailers")
public class RetailerController {

    private final RetailerRepository retailerRepository;

    public RetailerController(RetailerRepository retailerRepository) {
        this.retailerRepository = retailerRepository;
    }

    @GetMapping
    public List<Retailer> getAllRetailers() {
        return retailerRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Retailer createRetailer(@Valid @RequestBody Retailer retailer) {
        retailer.setRetailerId(null);
        return retailerRepository.save(retailer);
    }

    @PutMapping("/{id}")
    public Retailer updateRetailer(@PathVariable String id, @Valid @RequestBody Retailer updated) {
        Retailer existing = retailerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Retailer ID not found"));
        existing.setRetailerName(updated.getRetailerName());
        existing.setShopName(updated.getShopName());
        existing.setPhone(updated.getPhone());
        existing.setEmail(updated.getEmail());
        existing.setAddress(updated.getAddress());
        return retailerRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRetailer(@PathVariable String id) {
        if (!retailerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Retailer ID not found");
        }
        retailerRepository.deleteById(id);
    }
}
