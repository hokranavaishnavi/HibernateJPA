package org.example.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAconfigClass {

    public static EntityManager config1() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vaishu");
        return emf.createEntityManager();
    }
}
