package com.b2b.inventory.repository;

import com.b2b.inventory.model.Retailer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RetailerRepository extends MongoRepository<Retailer, String> {
}
