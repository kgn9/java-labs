package com.kgn;

import com.kgn.dao.OwnerDao;
import com.kgn.dao.PetDao;
import com.kgn.entities.Owner;
import com.kgn.entities.Pet;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Console {
    public static void main(String[] args) {
        Pet pet = new Pet();
        pet.setName("Pet2");
        pet.setBreed("Breed2");
        pet.setColor("White");

        Owner owner = new Owner();
        owner.setName("Owner1");

        OwnerDao ownerDao = new OwnerDao();
        ownerDao.setUp("myUnit");
        ownerDao.save(owner);

        pet.setOwner(owner);

        PetDao petDao = new PetDao();
        petDao.setUp("myUnit");
        petDao.save(pet);
        petDao.close();
    }
}
