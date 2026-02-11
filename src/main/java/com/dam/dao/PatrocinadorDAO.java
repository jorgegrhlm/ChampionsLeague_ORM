package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Equipo;
import com.dam.model.Patrocinador;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/***
 * Esta clase se encarga del acceso a datos para la entidad Patrocinador.
 * @author Jorge Gomez
 */
public class PatrocinadorDAO {

    public void guardar(Patrocinador patrocinador) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(patrocinador);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Patrocinador buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Patrocinador.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Patrocinador patrocinador) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(patrocinador);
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
            Patrocinador p = em.find(Patrocinador.class, id);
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

    public Patrocinador buscarPorNombre(String nombre) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Patrocinador p WHERE p.nombre = :nombre", Patrocinador.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (Exception e) {
            return null; // si no lo encuentra
        } finally {
            em.close();
        }
    }

    public List<Patrocinador> listarTodos() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Patrocinador p", Patrocinador.class).getResultList();
        } finally {
            em.close();
        }
    }
}