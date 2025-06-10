package com.kgn.lab3;

import com.kgn.entities.Owner;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class OwnerApiTest {
    @LocalServerPort
    private int port;
    private String API_ROOT;

    @BeforeEach
    public void setUp() {
        API_ROOT = "http://localhost:" + port + "/api/owner";
        RestAssured.port = port;
    }

    private static @NotNull LocalDate randomDateBetween(
            @NotNull LocalDate startInclusive,
            @NotNull LocalDate endExclusive) {
        long startEpochDay = startInclusive.toEpochDay();
        long endEpochDay = endExclusive.toEpochDay();
        long randomDay = ThreadLocalRandom
                .current()
                .nextLong(startEpochDay, endEpochDay);

        return LocalDate.ofEpochDay(randomDay);
    }

    private @NotNull Owner createRandomOwner() {
        Owner owner = new Owner();
        owner.setName(randomAlphabetic(10));
        owner.setBirthDate(randomDateBetween(LocalDate.of(1980, 1, 1), LocalDate.now()));

        return owner;
    }

    private Response postOwner(Owner owner) {
        return RestAssured.given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(owner)
                .post(API_ROOT);
    }

    @Test
    public void postOwnerCreatedTest() {
        Assertions.assertEquals(HttpStatus.CREATED.value(), postOwner(createRandomOwner()).statusCode());
    }

    @Test
    public void postInvalidOwnerBadRequestTest() {
        Owner owner = createRandomOwner();
        owner.setBirthDate(null);
        owner.setName(null);

        Assertions.assertEquals(HttpStatus.BAD_REQUEST.value(), postOwner(owner).statusCode());
    }

    @Test
    public void getOwnerByIdOKTest() {
        Owner owner = createRandomOwner();
        String uri = API_ROOT + "/" + postOwner(owner).jsonPath().get("id");
        Response response = RestAssured.get(uri);

        Assertions.assertEquals(HttpStatus.OK.value(), response.statusCode());
        Assertions.assertEquals(owner.getName(), response.jsonPath().get("name"));
    }

    @Test
    public void getOwnerByNameOKTest() {
        Owner owner = createRandomOwner();
        String url = API_ROOT + "/name/" + postOwner(owner).jsonPath().get("name");
        Response response = RestAssured.get(url);

        Assertions.assertEquals(HttpStatus.OK.value(), response.statusCode());
    }

    @Test
    public void getInvalidOwnerByIdNotFoundTest() {
        Response response = RestAssured.get(API_ROOT + "/" + randomNumeric(4));

        Assertions.assertEquals(HttpStatus.NOT_FOUND.value(), response.statusCode());
    }

    @Test
    public void getInvalidOwnerByNameNotFoundTest() {
        Response response = RestAssured.get(API_ROOT + "/name/" + randomAlphabetic(10));

        Assertions.assertEquals(HttpStatus.NOT_FOUND.value(), response.statusCode());
    }
}
