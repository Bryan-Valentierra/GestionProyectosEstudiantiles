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
public class Actividad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_actividad;
    private String nombre;
    private String descripcion;

    @Temporal(TemporalType.DATE)
    private Date fecha_entrega;

    @ManyToOne
    @JoinColumn(name = "id_proyecto")
    private Proyecto proyecto;

    // Getters y Setters
    public Long getId_actividad() { return id_actividad; }
    public void setId_actividad(Long id) { this.id_actividad = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String desc) { this.descripcion = desc; }
    public Date getFecha_entrega() { return fecha_entrega; }
    public void setFecha_entrega(Date fecha) { this.fecha_entrega = fecha; }
    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto proy) { this.proyecto = proy; }
}