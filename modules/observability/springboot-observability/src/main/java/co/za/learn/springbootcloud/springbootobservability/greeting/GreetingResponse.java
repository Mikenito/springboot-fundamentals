package co.za.learn.springbootcloud.springbootobservability.greeting;

public record GreetingResponse(
    String message,
    String application,
    String status
) { }
