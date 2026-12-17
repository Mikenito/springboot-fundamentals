package co.za.learn.springbootcloud.springbootobservability.metrics;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Component;

import java.util.function.Supplier;

@Component
public class GreetingProcessingMetrics {

    private final MeterRegistry meterRegistry;

    public GreetingProcessingMetrics(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public <T> T recordProcessingTime(Supplier<T> operation) {

        Timer.Sample sample = Timer.start(meterRegistry);

        try {
            return operation.get();
        }finally {
            sample.stop(
                    Timer.builder("greetings.processings")
                            .description("Greeting processing duration")
                            .tags("operation", "greeting")
                            .register(meterRegistry)
            );
        }
    }

}
