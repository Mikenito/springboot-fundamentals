package co.za.learn.springbootcloud.demoaop.service;

import co.za.learn.springbootcloud.demoaop.model.GreetingResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class GreetingService implements Greeting{

    public GreetingResponse getGreeting(String name) {
//        log.info("greetingService.getGreeting() invoked");
        return new GreetingResponse("Hello, " + name + "!");
    }

    public void farewell(String name) {
//        log.info("greetingService.farewell() invoked");
    }

}
