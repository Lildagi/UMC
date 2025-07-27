package ru.mts.media.platform.umc.api.gql.event;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.lifecycle.Startables;

import javax.sql.DataSource;

@TestConfiguration
public class PostgresTestContainerConfig {

    @Container
    public static final PostgreSQLContainer<?> postgresContainer = new PostgreSQLContainer<>("postgres:13.3")
        .withDatabaseName("test_db")
        .withUsername("test_user")
        .withPassword("test_password");

    @Bean
    public PostgreSQLContainer<?> postgresqlContainer() {
        Startables.deepStart(postgresContainer).join();
        return postgresContainer;
    }

    @Bean
    public DataSource dataSource(PostgreSQLContainer<?> postgresqlContainer) {
        return DataSourceBuilder.create()
            .driverClassName(postgresqlContainer.getDriverClassName())
            .url(postgresqlContainer.getJdbcUrl())
            .username(postgresqlContainer.getUsername())
            .password(postgresqlContainer.getPassword())
            .build();
    }
}
