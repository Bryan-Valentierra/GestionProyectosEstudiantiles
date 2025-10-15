package com.mycompany.gestionproyectosestudiantiles.service;

import com.mycompany.gestionproyectosestudiantiles.model.Actividad;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class ActividadService {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectosPU");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Actividad crear(Actividad actividad) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(actividad);
            em.getTransaction().commit();
            return actividad;
        } finally {
            em.close();
        }
    }

    public List<Actividad> listar() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT a FROM Actividad a", Actividad.class).getResultList();
        } finally {
            em.close();
        }
    }
    
    public Actividad obtenerPorId(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Actividad.class, id);
        } finally {
            em.close();
        }
    }
    
    public void actualizar(Actividad actividad) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(actividad);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Actividad actividad = em.find(Actividad.class, id);
            if (actividad != null) {
                em.remove(actividad);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}