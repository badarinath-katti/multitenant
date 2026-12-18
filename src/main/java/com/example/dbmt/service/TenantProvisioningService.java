package com.example.dbmt.service;

import com.example.dbmt.entity.AllowedTenant;
import com.example.dbmt.repository.AllowedTenantRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Service
public class TenantProvisioningService {

    private final DataSource dataSource;
    private final AllowedTenantRepository allowedTenantRepository;

    private static final String KEYCLOAK_BASE = "http://localhost:8080/realms/";

    public TenantProvisioningService(DataSource dataSource,
                                     AllowedTenantRepository allowedTenantRepository) {
        this.dataSource = dataSource;
        this.allowedTenantRepository = allowedTenantRepository;
    }

    @PostConstruct
    public void createSystemTables() {
        try (Connection connection = dataSource.getConnection();
             Statement stmt = connection.createStatement()) {

            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS public.allowed_tenants (
                        issuer VARCHAR(255) PRIMARY KEY
                    )
                    """);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to create system tables", e);
        }
    }

    public void provisionTenant(String tenantId) {
        try (Connection connection = dataSource.getConnection();
             Statement stmt = connection.createStatement()) {

            stmt.execute("CREATE SCHEMA IF NOT EXISTS \"" + tenantId + "\"");

            stmt.execute("""
                  CREATE TABLE IF NOT EXISTS "%s".products (
                      id          BIGSERIAL PRIMARY KEY,
                      name        VARCHAR(255) NOT NULL,
                      description VARCHAR(255),
                      price       FLOAT
                  )
                  """.formatted(tenantId));

        } catch (SQLException e) {
            throw new RuntimeException("Failed to provision tenant: " + tenantId, e);
        }

        String issuer = KEYCLOAK_BASE + tenantId;
        if (!allowedTenantRepository.existsByIssuer(issuer)) {
            allowedTenantRepository.save(new AllowedTenant(issuer));
        }

        System.out.println("Provisioned tenant: " + tenantId);
    }
}
