package com.nextstep.coreapi.assessment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.nextstep.coreapi.assessment.dto.AssessmentResponse;
import com.nextstep.coreapi.assessment.dto.CreateAssessmentRequest;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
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
public class AssessmentApiTests {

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
                .build();
        when(jwtDecoder.decode("test-token")).thenReturn(jwt);

        Jwt jwt2 = Jwt.withTokenValue("other-token")
                .header("alg", "none")
                .subject("user-2")
                .build();
        when(jwtDecoder.decode("other-token")).thenReturn(jwt2);
    }

    @Test
    public void savedAssessmentCanBeReadBack() {
        // Arrange
        Set<Long> skillIds = Set.of(1L, 5L, 12L);
        Set<Long> interestIds = Set.of(5L, 9L);
        CreateAssessmentRequest request = new CreateAssessmentRequest(10, null, null, skillIds, interestIds);
        // Act
        var saved = restTestClient
                .post()
                .uri("/api/v1/assessments")
                .header("Authorization", "Bearer test-token")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus()
                .isCreated()
                .expectBody(AssessmentResponse.class)
                .returnResult()
                .getResponseBody();

        AssessmentResponse found = restTestClient
                .get()
                .uri("/api/v1/assessments/{id}", saved.id())
                .header("Authorization", "Bearer test-token")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(AssessmentResponse.class)
                .returnResult()
                .getResponseBody();
        // Assert
        assertThat(found).usingRecursiveComparison().isEqualTo(saved);
    }

    @Test
    public void noAssessmentWithoutToken() {
        restTestClient
                .get()
                .uri("/api/v1/assessments/{id}", 3)
                .exchange()
                .expectStatus()
                .isUnauthorized();
    }

    @Test
    public void otherUserCannotReadAssessment() {
        // Arrange
        Set<Long> skillIds = Set.of(1L, 5L, 12L);
        Set<Long> interestIds = Set.of(5L, 9L);
        CreateAssessmentRequest request = new CreateAssessmentRequest(10, null, null, skillIds, interestIds);
        // Act
        var saved = restTestClient
                .post()
                .uri("/api/v1/assessments")
                .header("Authorization", "Bearer test-token")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus()
                .isCreated()
                .expectBody(AssessmentResponse.class)
                .returnResult()
                .getResponseBody();

        restTestClient
                .get()
                .uri("/api/v1/assessments/{id}", saved.id())
                .header("Authorization", "Bearer other-token")
                .exchange()
                .expectStatus()
                .isNotFound();
    }
}
