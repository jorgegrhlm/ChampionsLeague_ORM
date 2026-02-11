package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.ClasificacionEntrada;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/***
 * Esta clase se encarga del acceso a datos para la tabla de clasificación.
 * @author Jorge Gomez
 */
public class ClasificacionDAO {

    public void guardarOActualizar(ClasificacionEntrada entrada) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            if (entrada.getId() == null) {
                em.persist(entrada);
            } else {
                em.merge(entrada);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public ClasificacionEntrada buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(ClasificacionEntrada.class, id);
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            ClasificacionEntrada entrada = em.find(ClasificacionEntrada.class, id);
            if (entrada != null) {
                em.remove(entrada);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<ClasificacionEntrada> obtenerClasificacionOrdenada(Long temporadaId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = "SELECT c FROM ClasificacionEntrada c WHERE c.temporada.id = :id " +
                    "ORDER BY c.puntos DESC, (c.golesFavor - c.golesContra) DESC, c.golesFavor DESC";
            return em.createQuery(jpql, ClasificacionEntrada.class)
                    .setParameter("id", temporadaId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}