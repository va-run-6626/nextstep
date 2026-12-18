package com.nextstep.coreapi;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.client.RestTestClient;

/**
 * CoreApplicationTests
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class CoreApplicationTests {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void healthEndpointReportsUp() {
        // Act
        var responseReadiness =
                restTestClient.get().uri("/actuator/health/readiness").exchange();
        var responseliveness =
                restTestClient.get().uri("/actuator/health/liveness").exchange();

        // Assert
        responseReadiness
                .expectStatus()
                .isOk()
                .expectBody(String.class)
                .value(body -> assertThat(body).contains("UP"));
        responseliveness
                .expectStatus()
                .isOk()
                .expectBody(String.class)
                .value(body -> assertThat(body).contains("UP"));
    }
}
