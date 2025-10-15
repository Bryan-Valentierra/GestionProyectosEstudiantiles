package com.mycompany.gestionproyectosestudiantiles.service;

import com.mycompany.gestionproyectosestudiantiles.model.Entregable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class EntregableService {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectosPU");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Entregable crear(Entregable entregable) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entregable);
            em.getTransaction().commit();
            return entregable;
        } finally {
            em.close();
        }
    }

    public List<Entregable> listar() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT e FROM Entregable e", Entregable.class).getResultList();
        } finally {
            em.close();
        }
    }
    
    public Entregable obtenerPorId(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Entregable.class, id);
        } finally {
            em.close();
        }
    }
    
    public void actualizar(Entregable entregable) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entregable);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Entregable entregable = em.find(Entregable.class, id);
            if (entregable != null) {
                em.remove(entregable);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}