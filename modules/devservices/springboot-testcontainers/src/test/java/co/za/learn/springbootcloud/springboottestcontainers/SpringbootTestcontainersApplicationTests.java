package co.za.learn.springbootcloud.springboottestcontainers;

import co.za.learn.springbootcloud.springboottestcontainers.config.CustomTestcontainerConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@ImportTestcontainers({CustomTestcontainerConfig.class})
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Slf4j
class SpringbootTestcontainersApplicationTests {

//    private static final Logger log = LoggerFactory.getLogger(SpringbootTestcontainersApplicationTests.class);

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    private PostgreSQLContainer postgresContainer;

    @Test
    @Disabled
    void contextLoads() {
    }

    @BeforeAll
    void populateMockDataIntoTable() {
        assertThat(postgresContainer.isRunning()).isTrue();

        jdbcTemplate.execute("create table users (id SERIAL PRIMARY KEY, name VARCHAR(50))");
        jdbcTemplate.update("insert into users (name) values (?)", "miko");
    }

    @Test
    void establishConnectionTest() {
        log.info("Established connection test");
        Integer res = jdbcTemplate.queryForObject("select 1", Integer.class);
        assertThat(res).isOne();
    }

    @Test
    void queryUserDatabaseRecord() {
        log.info("Querying User table for inserted user");
        String name = jdbcTemplate.queryForObject("select name from users where id=1", String.class);
        log.info("DB Results: {}", name);
        assertThat(name).isEqualTo("miko");
    }

}
