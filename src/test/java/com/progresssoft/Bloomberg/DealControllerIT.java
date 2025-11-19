package com.progresssoft.Bloomberg;

import com.progresssoft.Bloomberg.dto.DealDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class DealControllerIT {

    @LocalServerPort
    int port;

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void registerPgProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "update");
    }

    @BeforeAll
    static void beforeAll() {
        // nothing to do — container started by Testcontainers
    }

    @AfterAll
    static void afterAll() {
        // container will be stopped automatically
    }

    @Test
    void importDeal_api_success() {
        RestAssured.port = port;

        DealDto dto = DealDto.builder()
                .dealId("IT-1")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("50.00")
                .build();

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post("/api/deals/import")
                .then()
                .statusCode(200)
                .body("dealId", equalTo("IT-1"))
                .body("fromCurrency", equalTo("USD"));
    }

    @Test
    void importDeal_api_duplicate_returns500_or_error() {
        RestAssured.port = port;

        DealDto dto = DealDto.builder()
                .dealId("IT-2")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2024-11-13T15:30:00Z")
                .amount("10.00")
                .build();

        // first insert
        RestAssured.given().contentType(ContentType.JSON).body(dto).post("/api/deals/import").then().statusCode(200);

        // second insert should produce error (service throws DealAlreadyExistsException)
        RestAssured.given().contentType(ContentType.JSON).body(dto).post("/api/deals/import")
                .then()
                .statusCode(anyOf(equalTo(500), equalTo(409)));
    }
}
