package co.za.learn.springbootcloud.springboottestcontainers.config;

import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

public interface CustomTestcontainerConfig {

    @Container
    @ServiceConnection
    PostgreSQLContainer postgresContainer = new PostgreSQLContainer(DockerImageName.parse("postgres:latest"))
            .withDatabaseName("test_database")
            .withUsername("test") // these are default connection credentials
            .withPassword("test");

}
