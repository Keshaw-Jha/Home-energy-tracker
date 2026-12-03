package com.leetjourney.user_service.testsupport;

import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.TimeZone;

public abstract class PostgresTestcontainersBase {

    static {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
    }

    @ServiceConnection
    @Container
    static PostgreSQLContainer postgresql = new PostgreSQLContainer("postgres:18")
            .withDatabaseName("home_energy_tracker")
            .withUsername("root")
            .withPassword("password");
}
