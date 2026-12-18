package com.example.dbmt.config;

import com.example.dbmt.context.TenantContext;
import com.example.dbmt.entity.Product;
import com.example.dbmt.repository.ProductRepository;
import com.example.dbmt.service.TenantProvisioningService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(ProductRepository repo,
                               TenantProvisioningService provisioningService) {
        return args -> {
            // 1. Provision schemas first
            provisioningService.provisionTenant("tenant-a");
            provisioningService.provisionTenant("tenant-b");

            // 2. Seed tenant-a data (only if empty)
            TenantContext.setTenantId("tenant-a");
            if (repo.count() == 0) {
                repo.save(new Product("Widget Pro",    "Professional widget",  99.99));
                repo.save(new Product("Widget Lite",   "Budget widget",        29.99));
                repo.save(new Product("Widget Bundle", "5-pack of widgets",   149.99));
            }

            // 3. Seed tenant-b data (only if empty)
            TenantContext.setTenantId("tenant-b");
            if (repo.count() == 0) {
                repo.save(new Product("Gadget X",    "Next-gen gadget",  199.99));
                repo.save(new Product("Gadget Mini", "Compact gadget",    79.99));
            }

            // 4. Always clear after manual use outside a request
            TenantContext.clear();

            System.out.println("Schemas provisioned and seed data loaded.");
        };
    }
}
