package com.mycompany.gestionproyectosestudiantiles.model;

import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_proyecto;
    private String nombre;
    private String descripcion;
    
    @Temporal(TemporalType.DATE)
    private Date fecha_inicio;
    
    @Temporal(TemporalType.DATE)
    private Date fecha_fin;

    @ManyToOne
    @JoinColumn(name = "id_docente")
    private Docente docente;

    // Getters y Setters
    public Long getId_proyecto() { return id_proyecto; }
    public void setId_proyecto(Long id) { this.id_proyecto = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String desc) { this.descripcion = desc; }
    public Date getFecha_inicio() { return fecha_inicio; }
    public void setFecha_inicio(Date fecha) { this.fecha_inicio = fecha; }
    public Date getFecha_fin() { return fecha_fin; }
    public void setFecha_fin(Date fecha) { this.fecha_fin = fecha; }
    public Docente getDocente() { return docente; }
    public void setDocente(Docente docente) { this.docente = docente; }
}