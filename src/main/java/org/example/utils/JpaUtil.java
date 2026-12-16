package org.example.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {

    private static final String PERSISTENCE_UNIT = "libraryPU";
    private static EntityManagerFactory emf;

    public static EntityManagerFactory getEntityManagerFactory(){

        if(emf == null){
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        }

        return emf;

    }

    public static EntityManager getEntityManager(){

        return getEntityManagerFactory().createEntityManager();

    }

    public static void close(){
        if(emf != null && emf.isOpen()){
            emf.close();
        }
    }
}
