package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Patrocinio;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/***
 * Esta clase se encarga del acceso a datos para la entidad intermedia Patrocinio.
 * @author Jorge Gomez
 */
public class PatrocinioDAO {

    public void guardar(Patrocinio patrocinio) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(patrocinio);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Patrocinio buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Patrocinio.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Patrocinio patrocinio) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(patrocinio);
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
            Patrocinio p = em.find(Patrocinio.class, id);
            if (p != null) {
                em.remove(p);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Patrocinio> listarPorEquipo(Long equipoId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Patrocinio p WHERE p.equipo.id = :id", Patrocinio.class)
                    .setParameter("id", equipoId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}