package co.za.learn.springbootwebmvc.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1")
public class HelloController {

    private static final Logger logger = Logger.getLogger(HelloController.class.getName());

    @GetMapping(value = "/hello")
    public Map<String, String> hello() {
        logger.info("Handling GET request for /api/v1/hello");
        return Map.of(
                "message", "Welcome to Spring Boot Web MVC!",
                "module", "springboot-webmvc",
                "status", "success");
    }

    @GetMapping(value = "/hello", params = "name")
    public Map<String, String> hello(@RequestParam("name") String name) {
        logger.info("Handling GET request for /api/v1/hello?name=" + name);
        return Map.of(
                "message", "Hello, " + name + "! Welcome to Spring Boot Web MVC!",
                "module", "springboot-webmvc",
                "status", "success");
    }
}
