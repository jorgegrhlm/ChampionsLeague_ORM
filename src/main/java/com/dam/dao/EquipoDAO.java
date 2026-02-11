package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Equipo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/*** Esta clase se encarga del acceso a datos para la entidad Equipo.
 * @author Jorge Gomez
 */
public class EquipoDAO {

    public void guardar(Equipo equipo) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(equipo);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Equipo buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Equipo.class, id);
        } finally {
            em.close();
        }
    }

    public List<Equipo> listarTodos() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT e FROM Equipo e", Equipo.class).getResultList();
        } finally {
            em.close();
        }
    }


    public Equipo buscarPorNombre(String nombre) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT e FROM Equipo e WHERE e.nombre = :nombre", Equipo.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (Exception e) {
            return null; // si no lo encuentra
        } finally {
            em.close();
        }
    }

    public void actualizar(Equipo equipo) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(equipo);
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
            // Primero buscamos la entidad para asegurarnos de que está en el contexto de persistencia
            Equipo equipo = em.find(Equipo.class, id);

            if (equipo != null) {
                em.remove(equipo);
            } else {
                System.out.println("No se encontró el equipo con ID: " + id);
            }

            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
