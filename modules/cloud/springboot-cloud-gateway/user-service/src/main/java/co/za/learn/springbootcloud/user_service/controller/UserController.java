package co.za.learn.springbootcloud.user_service.controller;

import co.za.learn.springbootcloud.user_service.User;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final Counter requestCounter;
    private final Timer requestProcessingTimer;

    public UserController(MeterRegistry meterRegistry) {
        this.requestCounter = Counter.builder("demo.requests.created")
                .description("Number of requests created")
                .register(meterRegistry);

        this.requestProcessingTimer = Timer.builder("demo.requests.processing.time")
                .description("Time taken to process requests")
                .register(meterRegistry);
    }

    @GetMapping
    public List<User> getAllUsers() {
        logger.info("--------------------------call getAllUsers-------------");
        return requestProcessingTimer.record(() -> {
            // Simulate some processing time
            try {
                Thread.sleep(100); // Simulate processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            requestCounter.increment();
            return List.of(
                    new User(1, "miko", "miko@example.com"),
                    new User(2, "john", "john@example.com"),
                    new User(3, "jane", "jane@example.com")
            );
        });
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable int id) {
        logger.info("--------------------------call getUser-------------");
        return requestProcessingTimer.record(() -> {
            // Simulate some processing time
            try {
                Thread.sleep(50); // Simulate processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            requestCounter.increment();
            return new User(id, "miko", "miko@example.com");
        });
    }
}
