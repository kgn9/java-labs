package com.kgn.lab2;

import com.kgn.lab2.dao.OwnerDao;
import com.kgn.lab2.dao.PetDao;
import com.kgn.lab2.entity.Owner;
import com.kgn.lab2.entity.Pet;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDate;
import java.util.Vector;

@Testcontainers
public class DaoTest
{
    @Container
    public static PostgreSQLContainer<?> testPG = new PostgreSQLContainer<>("postgres:latest")
            .withDatabaseName("testpg")
            .withUsername("testuser")
            .withPassword("1111")
            .withReuse(true);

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

    @Test
    @Order(1)
    public void addOwnerTest() {
        testPG.start();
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
        testPG.start();
        ownerDao.setUp("testUnit");
        ownerDao.save(owner);
        owner.setBirthDate(LocalDate.of(2001, 1, 1));
        ownerDao.update(owner);

        Owner savedOwner = ownerDao.getById(owner.getId());

        Assertions.assertEquals(LocalDate.of(2001, 1, 1), savedOwner.getBirthDate());
    }

    @Test
    @Order(3)
    public void addPetTest() {
        testPG.start();
        pet.setName("Test Pet");
        petDao.setUp("testUnit");
        petDao.save(pet);

        Pet savedPet = petDao.getById(pet.getId());

        Assertions.assertEquals(pet.getId(), savedPet.getId());
        Assertions.assertEquals("Test Pet", savedPet.getName());
    }

    @Test
    @Order(4)
    public void updatePetTest() {
        testPG.start();
        petDao.setUp("testUnit");
        petDao.save(pet);
        pet.setBirthDate(LocalDate.of(2001, 1, 1));
        petDao.update(pet);

        Pet savedPet = petDao.getById(pet.getId());

        Assertions.assertEquals(LocalDate.of(2001, 1, 1), savedPet.getBirthDate());
    }

    @Test
    @Order(5)
    public void givePetAnOwnerTest() {
        testPG.start();
        pet.setOwner(owner);
        petDao.setUp("testUnit");
        ownerDao.setUp("testUnit");
        ownerDao.save(owner);
        petDao.save(pet);

        Pet savedPet = petDao.getById(pet.getId());

        Assertions.assertEquals(owner, savedPet.getOwner());
    }

    @Test
    @Order(6)
    public void giveOwnerAPetTest() {
        testPG.start();
        owner.setPets(new Vector<>());
        owner.getPets().add(pet);
        ownerDao.setUp("testUnit");
        petDao.setUp("testUnit");
        petDao.save(pet);
        ownerDao.save(owner);

        Owner savedOwner = ownerDao.getById(owner.getId());

        Assertions.assertEquals(pet, savedOwner.getPets().iterator().next());
    }
}