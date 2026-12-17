package co.za.learn.springbootcloud.springbootobservability.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class GreetingMetrics {

    private final Counter greetingsCreated;

    public GreetingMetrics(MeterRegistry meterRegistry) {
        this.greetingsCreated = Counter.builder("greetings.created")
                .description("Total number of greetings created")
                .tag("application", "observability")
                .register(meterRegistry);
    }

    public void incrementGreetingsCreated() {
        greetingsCreated.increment();
    }



}
