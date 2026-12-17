package co.za.learn.springbootcloud.user_service.monitoring;

import org.jspecify.annotations.Nullable;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class UserHealthIndicator implements HealthIndicator {

    @Override
    public @Nullable Health health() {
        boolean healthy = true;
        if (healthy) {
            return Health.up()
                    .withDetails(Map.of(
                            "service", "User Service",
                            "message", "User Service is available",
                            "status", "UP"
                            )
                    ).build();
        }
        return Health.down()
                .withDetails(Map.of(
                        "service", "User Service",
                        "message", "User Service is not available",
                        "status", "DOWN"
                        )
                ).build();
    }
}
