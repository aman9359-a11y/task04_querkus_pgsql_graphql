package com.demo.health;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;

import jakarta.inject.Inject;
import javax.sql.DataSource;
import java.sql.Connection;

@Liveness
@ApplicationScoped
public class DatabaseHealthCheck implements HealthCheck {

    @Inject
    DataSource dataSource;

    @Override
    public HealthCheckResponse call() {

        try (Connection conn = dataSource.getConnection()) {

            if (conn.isValid(2)) {
                return HealthCheckResponse.up("Database is UP");
            } else {
                return HealthCheckResponse.down("Database is DOWN");
            }

        } catch (Exception e) {
            return HealthCheckResponse.down("Database error: " + e.getMessage());
        }
    }
}