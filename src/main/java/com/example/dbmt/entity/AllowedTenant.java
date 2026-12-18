package com.example.dbmt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "allowed_tenants", schema = "public")
public class AllowedTenant {

    @Id
    private String issuer;

    public AllowedTenant() {}

    public AllowedTenant(String issuer) {
        this.issuer = issuer;
    }

    public String getIssuer() { return issuer; }
    public void setIssuer(String issuer) { this.issuer = issuer; }
}
