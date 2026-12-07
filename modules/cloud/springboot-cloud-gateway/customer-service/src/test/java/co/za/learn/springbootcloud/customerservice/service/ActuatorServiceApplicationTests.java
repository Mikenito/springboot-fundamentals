package co.za.learn.springbootcloud.customerservice.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest
@AutoConfigureWebTestClient
public class ActuatorServiceApplicationTests {

    @Autowired private WebTestClient webTestClient;

    @Test
    public void shouldReturnActuatorHealth() {
        webTestClient.get().uri("/actuator/health").exchange().expectStatus().isOk();
    }

}
