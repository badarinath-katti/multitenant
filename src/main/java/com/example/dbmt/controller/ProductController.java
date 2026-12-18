package com.example.dbmt.controller;

import com.example.dbmt.context.TenantContext;
import com.example.dbmt.entity.Product;
import com.example.dbmt.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> realmAccess = jwt.getClaimAsMap("realm_access");
        List<?> roles = realmAccess != null ? (List<?>) realmAccess.get("roles") : List.of();

        return Map.of(
                "username", jwt.getClaimAsString("preferred_username"),
                "tenantId", TenantContext.getTenantId(),
                "email",    jwt.getClaimAsString("email"),
                "roles",    roles
        );
    }

    @GetMapping("/products")
    public List<Product> listProducts() {
        return productService.listAll();
    }

    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping("/products")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Product> createProduct(@RequestBody CreateProductRequest req) {
        Product created = productService.create(req.name(), req.description(), req.price());
        return ResponseEntity.status(201).body(created);
    }

    public record CreateProductRequest(String name, String description, Double price) {}
}
