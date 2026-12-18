package com.example.dbmt.repository;

import com.example.dbmt.entity.AllowedTenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllowedTenantRepository extends JpaRepository<AllowedTenant, String> {
    boolean existsByIssuer(String issuer);
}
