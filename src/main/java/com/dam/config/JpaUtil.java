package com.dam.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/*** Esta clase se encarga de gestionar la conexión única a la base de datos (EntityManagerFactory).
 * @author Jorge Gomez
 */
public class JpaUtil {

    private static final EntityManagerFactory emf = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
        try {
            // recuerda que el persistanceUnitName debe coincidir EXACTAMENTE con el nombre en persistence.xml
            return Persistence.createEntityManagerFactory("championsleague_orm");
        } catch (Throwable ex) {
            System.err.println("Fallo al crear el EntityManagerFactory inicial." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void close() {
        if (emf != null && !emf.isOpen()) {
            emf.close();
        }
    }
}
