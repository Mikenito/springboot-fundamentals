package co.za.learn.springbootcloud.springbootdocker.config;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.instrumentation.logback.appender.v1_0.OpenTelemetryAppender;
import org.springframework.stereotype.Component;

@Component
public class OtelLogConfig {

    OtelLogConfig(OpenTelemetry sdk){
        OpenTelemetryAppender.install(sdk);
    }

}
