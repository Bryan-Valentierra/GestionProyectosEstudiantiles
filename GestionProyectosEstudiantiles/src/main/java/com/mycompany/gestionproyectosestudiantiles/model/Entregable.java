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
public class Entregable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_entregable;
    private String estado; // (pendiente, en progreso, entregado)

    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha_subida;

    @ManyToOne
    @JoinColumn(name = "id_actividad")
    private Actividad actividad;

    @ManyToOne
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;

    // Getters y Setters
    public Long getId_entregable() { return id_entregable; }
    public void setId_entregable(Long id) { this.id_entregable = id; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Date getFecha_subida() { return fecha_subida; }
    public void setFecha_subida(Date fecha) { this.fecha_subida = fecha; }
    public Actividad getActividad() { return actividad; }
    public void setActividad(Actividad act) { this.actividad = act; }
    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante est) { this.estudiante = est; }
}