package com.kgn.lab2.dao;

import com.kgn.lab2.entity.Pet;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Collection;

public class PetDao implements Dao<Pet> {
    private EntityManagerFactory entityManagerFactory;
    private EntityManager entityManager;

    public void setUp(String persistenceUnit) {
        entityManagerFactory = Persistence.createEntityManagerFactory(persistenceUnit);
        entityManager = entityManagerFactory.createEntityManager();
    }

    public void close() {
        entityManager.close();
    }

    @Override
    public Pet save(Pet entity) {
        entityManager.getTransaction().begin();
        entityManager.persist(entity);
        entityManager.getTransaction().commit();

        return entity;
    }

    @Override
    public void deleteById(long id) {
        deleteByEntity(getById(id));
    }

    @Override
    public void deleteByEntity(Pet entity) {
        entityManager.remove(entity);
    }

    @Override
    public void deleteAll() {
        entityManager.getTransaction().begin();

        for (Pet entity : getAll()) {
            entityManager.remove(entity);
        }

        entityManager.getTransaction().commit();
    }

    @Override
    public Pet update(Pet entity) {
        entityManager.merge(entity);

        return entity;
    }

    @Override
    public Pet getById(long id) {
        return entityManager.find(Pet.class, id);
    }

    @Override
    public Collection<Pet> getAll() {
        return entityManager.createQuery("SELECT * FROM Pets", Pet.class).getResultList();
    }
}
