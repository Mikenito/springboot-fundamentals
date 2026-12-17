package co.za.learn.springbootcloud.springbootobservability.health;

import org.jspecify.annotations.Nullable;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

@Component
public class DatabaseHealthIndicator implements HealthIndicator {

//    private final DataSource dataSource = null;

//    public DatabaseHealthIndicator(DataSource dataSource) {
//        this.dataSource = dataSource;
//    }

    @Override
    public @Nullable Health health() {
        boolean valid = true;
        try {
            if(valid){
                return Health.up()
                        .withDetails(Map.of("database", "available"))
                        .build();
            }
            return Health.down()
                    .withDetails(Map.of("database", "connection validation failed"))
                    .build();
        } catch (Exception e) {
            return Health.down()
                    .withDetails(Map.of("database", "unavailable"))
                    .build();
        }
    }
}
