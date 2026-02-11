package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Temporada;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.util.List;

/***
 * Esta clase se encarga del acceso a datos para la entidad Temporada.
 * @author Jorge Gomez
 */
public class TemporadaDAO {

    public void guardar(Temporada temporada) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(temporada);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Temporada buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Temporada.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Temporada temporada) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(temporada);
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
            Temporada temporada = em.find(Temporada.class, id);
            if (temporada != null) {
                em.remove(temporada);
            } else {
                System.out.println("No se encontró la temporada con ID: " + id);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Temporada buscarPorAnio(int anio) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<Temporada> query = em.createQuery("SELECT t FROM Temporada t WHERE t.anio = :anio", Temporada.class);
            query.setParameter("anio", anio);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    // Opcional: listar todas
    public List<Temporada> listarTodas() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Temporada t", Temporada.class).getResultList();
        } finally {
            em.close();
        }
    }
}