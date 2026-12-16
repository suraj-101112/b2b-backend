package com.b2b.inventory.config;

import com.b2b.inventory.model.*;
import com.b2b.inventory.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(
            AdminRepository adminRepo,
            SupplierRepository supplierRepo,
            ProductRepository productRepo,
            RetailerRepository retailerRepo,
            InventoryRepository inventoryRepo,
            OrderRepository orderRepo,
            PaymentRepository paymentRepo) {
        return args -> {
            if (adminRepo.count() == 0) {
                adminRepo.save(new Admin("admin", "admin123", "System Administrator"));
            }

            if (supplierRepo.count() == 0 && productRepo.count() == 0) {
                Supplier s1 = supplierRepo.save(new Supplier(
                        "Rajesh Sharma", "Apex Industrial Supply", "+91-9810011223",
                        "rajesh@apexsupply.com", "Plot 14, Okhla Industrial Area, New Delhi"));
                Supplier s2 = supplierRepo.save(new Supplier(
                        "Elena Vance", "NovaTech Wholesale", "+1-415-555-0192",
                        "elena@novatech.io", "420 Market St, San Francisco, CA"));

                Product p1 = productRepo.save(new Product(
                        "Industrial Barcode Scanner", "Hardware",
                        "High-speed 2D wireless warehouse scanner", 149.99, s1.getSupplierId()));
                Product p2 = productRepo.save(new Product(
                        "Heavy-Duty Packing Tape (Case of 36)", "Packaging",
                        "48mm x 100m reinforced acrylic adhesive tape", 42.50, s1.getSupplierId()));
                Product p3 = productRepo.save(new Product(
                        "Thermal Shipping Labels (10,000 Roll)", "Packaging",
                        "4x6 direct thermal perforated labels", 89.00, s2.getSupplierId()));

                inventoryRepo.save(new Inventory(p1.getProductId(), 45));
                inventoryRepo.save(new Inventory(p2.getProductId(), 120));
                inventoryRepo.save(new Inventory(p3.getProductId(), 18));
            }

            if (retailerRepo.count() == 0) {
                Retailer r1 = retailerRepo.save(new Retailer(
                        "Vikram Patel", "Metro Mart Wholesale", "+91-9820044556",
                        "vikram@metromart.in", "12 MG Road, Bengaluru"));
                Retailer r2 = retailerRepo.save(new Retailer(
                        "Sarah Jenkins", "Urban Supply Co.", "+1-312-555-0148",
                        "sarah@urbansupply.com", "88 West Loop, Chicago, IL"));

                if (orderRepo.count() == 0) {
                    Order o1 = orderRepo.save(new Order(r1.getRetailerId(), 1499.90, "Delivered"));
                    Order o2 = orderRepo.save(new Order(r2.getRetailerId(), 425.00, "Pending"));

                    if (paymentRepo.count() == 0) {
                        paymentRepo.save(new Payment(o1.getOrderId(), 1499.90, "Bank Transfer", "Completed"));
                        paymentRepo.save(new Payment(o2.getOrderId(), 425.00, "UPI / Wire", "Pending"));
                    }
                }
            }
        };
    }
}
