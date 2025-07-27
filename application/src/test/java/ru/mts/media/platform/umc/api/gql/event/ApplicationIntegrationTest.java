package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsQueryExecutor;
import graphql.ExecutionResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.lifecycle.Startables;
import ru.mts.media.platform.umc.Application;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgDao;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static ru.mts.media.platform.umc.api.gql.event.PostgresTestContainerConfig.postgresContainer;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    classes = {PostgresTestContainerConfig.class, Application.class})
@ActiveProfiles("test")
@DisplayName("Интеграционные тесты GraphQL API")
class ApplicationIntegrationTest {

    @Autowired
    private DgsQueryExecutor dgsQueryExecutor;

    @Autowired
    private VenuePgDao venuePgDao;

    @DynamicPropertySource
    static void registerProperties(DynamicPropertyRegistry registry) {
        Startables.deepStart(postgresContainer).join();
        registry.add("spring.datasource.url", postgresContainer::getJdbcUrl);
        registry.add("spring.datasource.username", postgresContainer::getUsername);
        registry.add("spring.datasource.password", postgresContainer::getPassword);
    }

    @Test
    @DisplayName("Создание и получение события")
    void shouldCreateAndFetchEvent() {
        var venue = new VenuePgEntity();
        String venueReferenceId = UUID.randomUUID().toString();
        venue.setBrand("test-brand");
        venue.setProvider("test-provider");
        venue.setExternalId("test-external-id-" + venueReferenceId);
        venue.setReferenceId(venueReferenceId);
        venue.setName("Test Venue");
        venuePgDao.save(venue);

        String eventName = "Test Event";
        var startTimeLdt = LocalDateTime.now().plusDays(1).truncatedTo(ChronoUnit.SECONDS);
        var endTimeLdt = startTimeLdt.plusHours(2);
        String startTime = startTimeLdt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        String endTime = endTimeLdt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        String createEventMutation = """
                mutation CreateEvent($input: CreateEventInput!) {
                  createEvent(input: $input) {
                    id
                    name
                    startTime
                    endTime
                    venue {
                      id
                      name
                    }
                  }
                }
                """;

        Map<String, Object> inputMap = Map.of(
                "venueReferenceId", venueReferenceId,
                "name", eventName,
                "startTime", startTime,
                "endTime", endTime
        );

        ExecutionResult executionResult = dgsQueryExecutor.execute(createEventMutation, Map.of("input", inputMap));
        assertTrue(executionResult.getErrors().isEmpty(), "GraphQL errors: " + executionResult.getErrors());

        Map<String, Object> result = executionResult.getData();
        assertNotNull(result);
        Map<String, Object> createdEvent = (Map<String, Object>) result.get("createEvent");
        assertNotNull(createdEvent);
        assertEquals(eventName, createdEvent.get("name"));
        assertEquals(startTime, createdEvent.get("startTime"));

        String eventsQuery = """
                query {
                  events {
                    id
                    name
                  }
                }
                """;

        List<Map<String, Object>> events = dgsQueryExecutor.executeAndExtractJsonPath(eventsQuery, "data.events");
        assertFalse(events.isEmpty());

        boolean eventFound = events.stream().anyMatch(e -> eventName.equals(e.get("name")));
        assertTrue(eventFound, "Созданное событие не найдено в списке событий");
    }

    @Test
    @DisplayName("Получение списка мест проведения")
    void shouldFetchVenues() {
        var venue = new VenuePgEntity();
        String venueReferenceId = UUID.randomUUID().toString();
        venue.setBrand("test-brand-for-fetch");
        venue.setProvider("test-provider-for-fetch");
        venue.setExternalId("test-external-id-for-fetch-" + venueReferenceId);
        venue.setReferenceId(venueReferenceId);
        venue.setName("Test Venue For Fetch");
        venuePgDao.save(venue);

        String venuesQuery = """
                query {
                  venues {
                    id
                    name
                  }
                }
                """;

        List<Map<String, Object>> venues = dgsQueryExecutor.executeAndExtractJsonPath(venuesQuery, "data.venues");
        assertFalse(venues.isEmpty());

        boolean venueFound = venues.stream().anyMatch(v -> "Test Venue For Fetch".equals(v.get("name")));
        assertTrue(venueFound, "Созданное место проведения не найдено в списке");
    }
}
