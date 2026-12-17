package co.za.learn.springbootcloud.user_service.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest
//@TestPropertySource(properties = {
//        "management.endpoints.web.exposure.include=*",
//        "management.server.port=0",
//        "local.management.port=${management.server.port}"
//})
@AutoConfigureRestTestClient
public class ActuatorServiceApplicationTests {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    public void shouldReturnActuatorHealth() {
        restTestClient.get().uri("/actuator/health").exchange().expectStatus().isOk();
    }

//    @Test
//    public void shouldReturnOkWhenActuatorManagementEndpointIsCalled(@LocalManagementPort int port) {
//        restTestClient.get().uri("http://localhost:{port}/actuator").exchange().expectStatus().isOk();
//    }
}
