package co.za.learn.springbootcloud.customerservice.controller;

import co.za.learn.springbootcloud.customerservice.entity.Customer;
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
@RequestMapping("api/customers")
public class CustomerController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

    private Counter requestCounter;
    private Timer requestProcessingTimer;

    public CustomerController(MeterRegistry meterRegistry) {
        this.requestCounter = Counter.builder("demo.requests.created")
                .description("Number of requests created")
                .register(meterRegistry);

        this.requestProcessingTimer = Timer.builder("demo.requests.processing.time")
                .description("Time taken to process requests")
                .register(meterRegistry);
    }

    @GetMapping
    public List<Customer> getCustomers() {
        logger.info("---------------call customers------------------------");
        return requestProcessingTimer.record(() -> {
            // Simulate some processing time
            try {
                Thread.sleep(100); // Simulate processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            requestCounter.increment();
            return List.of(
                    new Customer(1, "Consulsion", "consulsion@example.com", true),
                    new Customer(2, "LLM", "llm@example.com", true)
            );
        });
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable int id) {
        logger.info("---------------call customer------------------------");
        return requestProcessingTimer.record(() -> {
            // Simulate some processing time
            try {
                Thread.sleep(100); // Simulate processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            requestCounter.increment();
            return new Customer(1, "Consulsion", "consulsion@example.com", true);
        });
    }
}
