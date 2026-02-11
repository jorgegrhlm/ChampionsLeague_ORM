package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Deportista;
import com.dam.model.Equipo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/***
 * Esta clase se encarga del acceso a datos para la entidad Deportista.
 * @author Jorge Gomez
 */
public class DeportistaDAO {

    public void guardar(Deportista deportista) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(deportista);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Deportista buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Deportista.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Deportista deportista) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(deportista);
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
            Deportista deportista = em.find(Deportista.class, id);
            if (deportista != null) {
                em.remove(deportista);
            } else {
                System.out.println("No se encontró el deportista con ID: " + id);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Deportista buscarPorNombre(String nombre) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT d FROM Deportista d WHERE d.nombre = :nombre", Deportista.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (Exception e) {
            return null; // si no lo encuentra
        } finally {
            em.close();
        }
    }

    public List<Deportista> listarTodos() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT d FROM Deportista d", Deportista.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Deportista> listarPorEquipo(Long equipoId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT d FROM Deportista d WHERE d.equipo.id = :id", Deportista.class)
                    .setParameter("id", equipoId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}