package co.za.learn.springbootcloud.user_service.controller;

import co.za.learn.springbootcloud.user_service.User;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @TestConfiguration
    static class MetricsTestConfig {
        @Bean
        public MeterRegistry meterRegistry() {
            return new SimpleMeterRegistry();
        }
    }

    @Autowired private MockMvc mockMvc;

    @Autowired
    private MeterRegistry meterRegistry;

    @Test
    void whenGetUsersShouldReturnNonEmptyList() throws Exception {
        User user = createUser();
        mockMvc.perform(get("/api/users").accept("application/json"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isNotEmpty())
                .andExpect(jsonPath("$").value(hasSize(3)))
                .andExpect(jsonPath("$[0].id").value(user.id()));

    }

    @Test
    void whenGetUsersShouldReturnUser1() throws Exception {
        User user = createUser();
        mockMvc.perform(get("/api/users/1").accept("application/json"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(user.id()))
                .andExpect(jsonPath("$.username").value(user.username()))
                .andExpect(jsonPath("$.email").value(user.email()));

    }

    private static User createUser() {
        return new User(1, "miko", "miko@example.com");
    }
}
