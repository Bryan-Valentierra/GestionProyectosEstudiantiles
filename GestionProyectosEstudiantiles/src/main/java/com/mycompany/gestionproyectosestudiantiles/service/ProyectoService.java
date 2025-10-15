package com.mycompany.gestionproyectosestudiantiles.service;

import com.mycompany.gestionproyectosestudiantiles.model.Proyecto;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class ProyectoService {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectosPU");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Proyecto crear(Proyecto proyecto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(proyecto);
            em.getTransaction().commit();
            return proyecto;
        } finally {
            em.close();
        }
    }

    public List<Proyecto> listar() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Proyecto p", Proyecto.class).getResultList();
        } finally {
            em.close();
        }
    }
    
    public Proyecto obtenerPorId(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Proyecto.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Proyecto proyecto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(proyecto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Proyecto proyecto = em.find(Proyecto.class, id);
            if (proyecto != null) {
                em.remove(proyecto);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}