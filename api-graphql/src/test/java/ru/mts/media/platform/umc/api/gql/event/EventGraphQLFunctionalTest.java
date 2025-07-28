package ru.mts.media.platform.umc.api.gql.event;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import ru.mts.media.platform.umc.Application;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = Application.class)
class EventGraphQLFunctionalTest {
    @Autowired TestRestTemplate restTemplate;

    @Test
    void createEvent_and_query() {
        String mutation = """
            mutation {
              createEvent(input: {venueReferenceIds: [], name: \"Test\", startTime: \"2024-01-01T10:00:00\", endTime: \"2024-01-01T12:00:00\"}) {
                id
                name
              }
            }
        """;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String body = String.format("{\"query\": \"%s\"}", mutation.replace("\"", "\\\""));
        ResponseEntity<String> response = restTemplate.postForEntity("/graphql", new HttpEntity<>(body, headers), String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Test");
    }
} 