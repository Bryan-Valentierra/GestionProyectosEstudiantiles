package com.mycompany.gestionproyectosestudiantiles.service;

import com.mycompany.gestionproyectosestudiantiles.model.Estudiante;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class EstudianteService {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectosPU");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Estudiante crear(Estudiante estudiante) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(estudiante);
            em.getTransaction().commit();
            return estudiante;
        } finally {
            em.close();
        }
    }

    public List<Estudiante> listar() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT e FROM Estudiante e", Estudiante.class).getResultList();
        } finally {
            em.close();
        }
    }
    
    public Estudiante obtenerPorId(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Estudiante.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Estudiante estudiante) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(estudiante);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Estudiante estudiante = em.find(Estudiante.class, id);
            if (estudiante != null) {
                em.remove(estudiante);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}