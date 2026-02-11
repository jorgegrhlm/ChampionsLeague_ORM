package com.dam.dao;

import com.dam.config.JpaUtil;
import com.dam.model.Transferencia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/***
 * Esta clase se encarga del acceso a datos para las transferencias (fichajes).
 * @author Jorge Gomez
 */
public class TransferenciaDAO {

    public void guardar(Transferencia transferencia) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(transferencia);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Transferencia buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Transferencia.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Transferencia transferencia) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.merge(transferencia);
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
            Transferencia t = em.find(Transferencia.class, id);
            if (t != null) {
                em.remove(t);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Transferencia> listarPorNombreDeportista(String nombre) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT t FROM Transferencia t WHERE t.deportista.nombre = :nombre ORDER BY t.fechaTransferencia DESC",
                            Transferencia.class)
                    .setParameter("nombre", nombre)
                    .getResultList();
        } finally {
            em.close();
        }
    }


    public List<Transferencia> listarTodas() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Transferencia t", Transferencia.class).getResultList();
        } finally {
            em.close();
        }
    }
}