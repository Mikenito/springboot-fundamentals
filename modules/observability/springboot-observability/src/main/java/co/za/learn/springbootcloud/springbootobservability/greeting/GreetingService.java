package co.za.learn.springbootcloud.springbootobservability.greeting;

import co.za.learn.springbootcloud.springbootobservability.metrics.GreetingMetrics;
import co.za.learn.springbootcloud.springbootobservability.metrics.GreetingProcessingMetrics;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    private static final Logger log = LoggerFactory.getLogger(GreetingService.class);

    private final ObservationRegistry observationRegistry;

    private final GreetingMetrics greetingMetrics;

    private final GreetingProcessingMetrics greetingProcessingMetrics;

    public GreetingService(ObservationRegistry observationRegistry, GreetingMetrics greetingMetrics, GreetingProcessingMetrics greetingProcessingMetrics) {
        this.observationRegistry = observationRegistry;
        this.greetingMetrics = greetingMetrics;
        this.greetingProcessingMetrics = greetingProcessingMetrics;
    }

    /**
     * This method is annotated with @Observed to enable automatic observation of the method execution.
     * The observation will be named "greeting.service" and will include low cardinality key
     * The method annotation approach requires the dependency: spring-boot-starter-aspectj to be included in the project.
     * It uses less boilerplate code and is more concise, but it may not provide as much flexibility as the programmatic approach.
     * */
    @Observed(
            name = "greeting.service",
            lowCardinalityKeyValues = {"operation", "get_greeting"},
            contextualName = "Greeting Service"
    )
    public GreetingResponse getGreetingAnnotation() {
        log.info("Generating greeting response annotation");
        this.greetingMetrics.incrementGreetingsCreated();
        return new GreetingResponse(
                "Observability learning journey",
                "observability",
                "RUNNING"
        );
    }

    public GreetingResponse getGreetingCustomMetric() {
        return this.greetingProcessingMetrics.recordProcessingTime(
                () -> {
                    log.info("Generating greeting response custom");

                    this.greetingMetrics.incrementGreetingsCreated();
                    return new GreetingResponse(
                            "Observability learning journey",
                            "observability",
                            "RUNNING"
                    );
                }
        );
    }

    public GreetingResponse getGreeting() {
        return Observation
                .createNotStarted("greeting.service",observationRegistry)
                .lowCardinalityKeyValue("operation", "get_greeting")
                .observe(() -> {

                    log.info("Generating greeting response");

                    this.greetingMetrics.incrementGreetingsCreated();

                    return new GreetingResponse(
                            "Observability learning journey",
                            "observability",
                            "RUNNING"
                    );

                });
    }
}
