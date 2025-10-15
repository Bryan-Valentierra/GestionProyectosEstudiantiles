package com.mycompany.gestionproyectosestudiantiles.service;

import com.mycompany.gestionproyectosestudiantiles.model.Docente;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class DocenteService {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectosPU");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Docente crear(Docente docente) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(docente);
            em.getTransaction().commit();
            return docente;
        } finally {
            em.close();
        }
    }

    public List<Docente> listar() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT d FROM Docente d", Docente.class).getResultList();
        } finally {
            em.close();
        }
    }
    
    public Docente obtenerPorId(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Docente.class, id);
        } finally {
            em.close();
        }
    }

    public void actualizar(Docente docente) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(docente);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Docente docente = em.find(Docente.class, id);
            if (docente != null) {
                em.remove(docente);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}