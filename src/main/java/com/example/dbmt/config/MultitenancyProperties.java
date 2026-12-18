package com.example.dbmt.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "multitenancy")
public class MultitenancyProperties {

    private List<String> allowedIssuers;

    public List<String> getAllowedIssuers() { return allowedIssuers; }
    public void setAllowedIssuers(List<String> allowedIssuers) { this.allowedIssuers = allowedIssuers; }
}
