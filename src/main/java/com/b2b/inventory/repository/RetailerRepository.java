package com.b2b.inventory.repository;

import com.b2b.inventory.model.Retailer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RetailerRepository extends JpaRepository<Retailer, Long> {
}
