package com.example.dbmt.controller;

import com.example.dbmt.service.TenantProvisioningService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantProvisioningService provisioningService;

    public TenantController(TenantProvisioningService provisioningService) {
        this.provisioningService = provisioningService;
    }

    @PostMapping("/{tenantId}/provision")
    public ResponseEntity<String> provision(@PathVariable String tenantId) {
        provisioningService.provisionTenant(tenantId);
        return ResponseEntity.ok("Tenant provisioned: " + tenantId);
    }
}
