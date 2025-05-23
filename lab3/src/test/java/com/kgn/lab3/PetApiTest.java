package com.kgn.lab3;

import com.kgn.entities.Pet;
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
public class PetApiTest {
    @LocalServerPort
    private int port;
    private String API_ROOT;

    @BeforeEach
    public void setUp() {
        API_ROOT = "http://localhost:" + port + "/api/pet";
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

    private @NotNull Pet createRandomPet() {
        Pet pet = new Pet();
        pet.setName(randomAlphabetic(10));
        pet.setBirthDate(randomDateBetween(LocalDate.of(1980, 1, 1), LocalDate.now()));

        return pet;
    }

    private Response postPet(Pet pet) {
        return RestAssured.given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(pet)
                .post(API_ROOT);
    }

    @Test
    public void postPetCreatedTest() {
        Assertions.assertEquals(HttpStatus.CREATED.value(), postPet(createRandomPet()).statusCode());
    }

    @Test
    public void postInvalidPetBadRequestTest() {
        Pet pet = createRandomPet();
        pet.setBirthDate(null);
        pet.setName(null);

        Assertions.assertEquals(HttpStatus.BAD_REQUEST.value(), postPet(pet).statusCode());
    }

    @Test
    public void getPetByIdOKTest() {
        Pet pet = createRandomPet();
        String uri = API_ROOT + "/" + postPet(pet).jsonPath().get("id");
        Response response = RestAssured.get(uri);

        Assertions.assertEquals(HttpStatus.OK.value(), response.statusCode());
        Assertions.assertEquals(pet.getName(), response.jsonPath().get("name"));
    }

    @Test
    public void getPetByNameOKTest() {
        Pet pet = createRandomPet();
        String url = API_ROOT + "/name/" + postPet(pet).jsonPath().get("name");
        Response response = RestAssured.get(url);

        Assertions.assertEquals(HttpStatus.OK.value(), response.statusCode());
    }

    @Test
    public void getInvalidPetByIdNotFoundTest() {
        Response response = RestAssured.get(API_ROOT + "/" + randomNumeric(4));

        Assertions.assertEquals(HttpStatus.NOT_FOUND.value(), response.statusCode());
    }

    @Test
    public void getInvalidPetByNameNotFoundTest() {
        Response response = RestAssured.get(API_ROOT + "/name/" + randomAlphabetic(10));

        Assertions.assertEquals(HttpStatus.NOT_FOUND.value(), response.statusCode());
    }
}
