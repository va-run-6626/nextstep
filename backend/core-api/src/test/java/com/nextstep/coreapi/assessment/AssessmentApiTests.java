package com.nextstep.coreapi.assessment;

import static org.assertj.core.api.Assertions.assertThat;

import com.nextstep.coreapi.assessment.dto.AssessmentResponse;
import com.nextstep.coreapi.assessment.dto.CreateAssessmentRequest;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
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

    @Container
    @ServiceConnection
    private static PostgreSQLContainer pSqlContainer = new PostgreSQLContainer(
            DockerImageName.parse("pgvector/pgvector:pg17").asCompatibleSubstituteFor("postgres"));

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
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(AssessmentResponse.class)
                .returnResult()
                .getResponseBody();
        // Assert
        assertThat(found).usingRecursiveComparison().isEqualTo(saved);
    }
}
