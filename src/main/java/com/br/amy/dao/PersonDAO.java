package com.br.amy.dao;

import com.br.amy.model.Person;

import javax.persistence.EntityManager;
import java.util.List;

public class PersonDAO {

    private final EntityManager em;

    public PersonDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Person person) {
        em.getTransaction().begin();
        em.persist(person);
        em.getTransaction().commit();
    }

    public Person findById(Integer id) {
        return em.find(Person.class, id);
    }

    public List<Person> findAll() {
        return em.createQuery("FROM Person", Person.class)
                .getResultList();
    }

    public Person update(Person person) {
        em.getTransaction().begin();
        Person merged = em.merge(person);
        em.getTransaction().commit();
        return merged;
    }

    public boolean delete(Integer id) {
        em.getTransaction().begin();
        Person person = em.find(Person.class, id);

        if (person != null) {
            em.remove(person);
            em.getTransaction().commit();
            return true;
        }

        em.getTransaction().rollback();
        return false;
    }
}
