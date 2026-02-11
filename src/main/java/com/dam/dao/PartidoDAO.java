package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Partido;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/***
 * Esta clase se encarga del acceso a datos para los partidos (encuentros).
 * @author Jorge Gomez
 */
public class PartidoDAO {

    public void guardar(Partido partido) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(partido);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Partido buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Partido.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Partido partido) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(partido);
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
            Partido partido = em.find(Partido.class, id);
            if (partido != null) {
                em.remove(partido);
            } else {
                System.out.println("No se encontró el partido con ID: " + id);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Partido> listarPorTemporada(Long temporadaId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Partido p WHERE p.temporada.id = :id ORDER BY p.jornada ASC", Partido.class)
                    .setParameter("id", temporadaId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}