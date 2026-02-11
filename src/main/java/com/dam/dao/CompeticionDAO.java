package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Competicion;
import com.dam.model.Equipo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

/***
 * Esta clase se encarga del acceso a datos para la Competición.
 * @author Jorge Gomez
 */
public class CompeticionDAO {

    public void guardar(Competicion competicion) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(competicion);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    public void actualizar(Competicion competicion) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(competicion);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            Competicion c = em.find(Competicion.class, id);
            if (c != null) {
                em.remove(c);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Competicion buscarPorNombre(String nombre) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Competicion c WHERE c.nombre = :nombre", Competicion.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (Exception e) {
            return null; // si no lo encuentra
        } finally {
            em.close();
        }
    }

    public Competicion obtenerCompeticion() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Competicion c", Competicion.class)
                    .setMaxResults(1)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
}