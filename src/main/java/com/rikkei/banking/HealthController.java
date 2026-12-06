package com.rikkei.banking;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    private final JdbcTemplate jdbcTemplate;

    public HealthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/db-check")
    public Map<String, Object> dbCheck() {
        String database = jdbcTemplate.queryForObject("SELECT current_database()", String.class);
        String version = jdbcTemplate.queryForObject("SELECT version()", String.class);
        return Map.of("status", "UP", "database", database, "version", version);
    }
}
