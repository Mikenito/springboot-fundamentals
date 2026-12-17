package co.za.learn.springbootcloud.demoaop.controller;

import co.za.learn.springbootcloud.demoaop.model.GreetingResponse;
import co.za.learn.springbootcloud.demoaop.service.GreetingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/")
@Slf4j
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("greetings")
    public GreetingResponse getGreeting(@RequestParam String name) {
//        log.info("greetingController.getGreeting() invoked, class {}", greetingService.getClass());
        return greetingService.getGreeting(name);
    }

    @GetMapping("farewell")
    public void farewell(@RequestParam String name) {
//        log.info("greetingController.farewell() invoked, class {}", greetingService.getClass());
        greetingService.farewell(name);
    }
}
