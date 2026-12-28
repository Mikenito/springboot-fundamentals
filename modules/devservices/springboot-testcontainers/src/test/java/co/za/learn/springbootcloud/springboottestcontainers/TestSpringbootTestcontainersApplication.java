package co.za.learn.springbootcloud.springboottestcontainers;

import org.springframework.boot.SpringApplication;

public class TestSpringbootTestcontainersApplication {

    public static void main(String[] args) {
        SpringApplication.from(SpringbootTestcontainersApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
