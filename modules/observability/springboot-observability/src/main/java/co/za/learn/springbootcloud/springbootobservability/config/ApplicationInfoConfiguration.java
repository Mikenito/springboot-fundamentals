package co.za.learn.springbootcloud.springbootobservability.config;

import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class ApplicationInfoConfiguration {

    @Bean
    InfoContributor applicationInfo() {
        return builder -> builder.withDetails(
                        Map.of(
                                "team", "Consulsion Engineering",
                                "environment", "development"
                        )
                ).withDetail("moreDetails", Map.of("more", "details"))
                .withDetail("even more",
                        Map.of("even", Map.of("sub", "details")
                        )
                );
    }
}
