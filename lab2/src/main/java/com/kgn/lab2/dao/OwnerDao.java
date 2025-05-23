package com.kgn.lab2.dao;

import com.kgn.lab2.entity.Owner;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Collection;

public class OwnerDao implements Dao<Owner> {
    private EntityManagerFactory entityManagerFactory;
    private EntityManager entityManager;

    public void setUp(String persistenceUnit) {
        entityManagerFactory = Persistence.createEntityManagerFactory(persistenceUnit);
        entityManager = entityManagerFactory.createEntityManager();
    }

    @Override
    public Owner save(Owner entity) {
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
    public void deleteByEntity(Owner entity) {
        entityManager.remove(entity);
    }

    @Override
    public void deleteAll() {
        entityManager.getTransaction().begin();

        for (Owner entity : getAll()) {
            entityManager.remove(entity);
        }

        entityManager.getTransaction().commit();
    }

    @Override
    public Owner update(Owner entity) {
        entityManager.merge(entity);

        return entity;
    }

    @Override
    public Owner getById(long id) {
        return entityManager.find(Owner.class, id);
    }

    @Override
    public Collection<Owner> getAll() {
        return entityManager.createQuery("SELECT * FROM Owners", Owner.class).getResultList();
    }
}
