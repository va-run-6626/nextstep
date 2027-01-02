package com.nextstep.coreapi.common.security;

import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Testcontainers
@AutoConfigureRestTestClient
public class SecurityConfigTests {

    @Autowired
    private RestTestClient restTestClient;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @Container
    @ServiceConnection
    private static PostgreSQLContainer pSqlContainer = new PostgreSQLContainer(
            DockerImageName.parse("pgvector/pgvector:pg17").asCompatibleSubstituteFor("postgres"));

    @BeforeEach
    void acceptTestToken() {
        Jwt jwt = Jwt.withTokenValue("test-token")
                .header("alg", "none")
                .subject("user-1")
                .claim("realm_access", Map.of("roles", List.of("USER")))
                .build();
        when(jwtDecoder.decode("test-token")).thenReturn(jwt);

        Jwt jwt2 = Jwt.withTokenValue("admin-token")
                .header("alg", "none")
                .subject("user-2")
                .claim("realm_access", Map.of("roles", List.of("ADMIN")))
                .build();
        when(jwtDecoder.decode("admin-token")).thenReturn(jwt2);
    }

    @Test
    public void userCannotOpenAdminPages() {
        restTestClient
                .get()
                .uri("/api/v1/admin/test")
                .header("Authorization", "Bearer test-token")
                .exchange()
                .expectStatus()
                .isForbidden();
    }

    @Test
    public void adminPassesTheAdminRule() {
        restTestClient
                .get()
                .uri("/api/v1/admin/test")
                .header("Authorization", "Bearer admin-token")
                .exchange()
                .expectStatus()
                .isNotFound();
    }
}
