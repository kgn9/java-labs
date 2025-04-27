package com.kgn.lab2;

import com.kgn.dao.OwnerDao;
import com.kgn.dao.PetDao;
import com.kgn.entities.Owner;
import com.kgn.entities.Pet;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDate;

@Testcontainers
public class DaoTest
{
    @Container
    public static PostgreSQLContainer<?> testPG = new PostgreSQLContainer<>("postgres:latest")
            .withDatabaseName("testpg")
            .withUsername("testuser")
            .withPassword("1111");

    Owner owner = new Owner();
    OwnerDao ownerDao = new OwnerDao();
    Pet pet = new Pet();
    PetDao petDao = new PetDao();

    @BeforeAll
    public static void connectToDB() {
        System.setProperty("test.db.url", testPG.getJdbcUrl());
        System.setProperty("test.db.username", testPG.getUsername());
        System.setProperty("test.db.password", testPG.getPassword());
    }

    /*@Before
    public void setUpTestObjects() {
        owner = new Owner();
        ownerDao = new OwnerDao();
        pet = new Pet();
        petDao = new PetDao();

        ownerDao.setUp();
        petDao.setUp();
    }*/

    @Test
    @Order(1)
    public void addOwnerTest() {
        owner.setName("Test Owner");
        ownerDao.setUp("testUnit");
        ownerDao.save(owner);

        Owner savedOwner = ownerDao.getById(owner.getId());

        Assertions.assertEquals(owner.getId(), savedOwner.getId());
        Assertions.assertEquals("Test Owner", savedOwner.getName());
    }

    @Test
    @Order(2)
    public void updateOwnerTest() {
        owner.setBirthDate(LocalDate.of(2001, 1, 1));
        ownerDao.setUp("testUnit");
        ownerDao.update(owner);

        Owner savedOwner = ownerDao.getById(owner.getId());

        Assertions.assertEquals(LocalDate.of(2001, 1, 1), savedOwner.getBirthDate());
    }

    @Test
    @Order(3)
    public void addPetTest() {
        pet.setName("Test Pet");
        petDao.setUp("testUnit");
        petDao.save(pet);

        Pet savedPet = petDao.getById(pet.getId());

        Assertions.assertEquals(pet.getId(), savedPet.getId());
        Assertions.assertEquals("Test Owner", savedPet.getName());
    }

    @Test
    @Order(4)
    public void updatePetTest() {
        pet.setBirthDate(LocalDate.of(2001, 1, 1));
        petDao.setUp("testUnit");
        petDao.update(pet);

        Pet savedPet = petDao.getById(pet.getId());

        Assertions.assertEquals(LocalDate.of(2001, 1, 1), savedPet.getBirthDate());
    }

    @Test
    @Order(5)
    public void givePetAnOwnerTest() {
        pet.setOwner(owner);
        petDao.setUp("testUnit");
        petDao.update(pet);

        Pet savedPet = petDao.getById(pet.getId());

        Assertions.assertEquals(owner, savedPet.getOwner());
    }

    @Test
    @Order(6)
    public void giveOwnerAPetTest() {
        owner.getPets().add(pet);
        ownerDao.setUp("testUnit");
        ownerDao.update(owner);

        Owner savedOwner = ownerDao.getById(owner.getId());

        Assertions.assertEquals(pet, savedOwner.getPets().iterator().next());
    }
}
