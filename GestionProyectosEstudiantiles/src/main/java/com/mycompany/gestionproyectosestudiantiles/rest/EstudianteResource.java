package com.mycompany.gestionproyectosestudiantiles.rest;

import com.mycompany.gestionproyectosestudiantiles.model.Estudiante;
import com.mycompany.gestionproyectosestudiantiles.service.EstudianteService;
import java.util.List;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {
    
    // La variable se declara con 's' minúscula
    private EstudianteService estudianteService = new EstudianteService();

    @GET
    public List<Estudiante> getEstudiantes() {
        return estudianteService.listar();
    }
    
    @GET
    @Path("/{id}")
    public Response getEstudiante(@PathParam("id") Long id) {
        Estudiante estudiante = estudianteService.obtenerPorId(id);
        if (estudiante == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(estudiante).build();
    }

    @POST
    public Response addEstudiante(Estudiante estudiante) {
        // CORRECCIÓN AQUÍ: Usar 'estudianteService' con 's' minúscula
        Estudiante nuevoEstudiante = estudianteService.crear(estudiante);
        return Response.status(Response.Status.CREATED).entity(nuevoEstudiante).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateEstudiante(@PathParam("id") Long id, Estudiante estudiante) {
        if (estudianteService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        estudiante.setId_estudiante(id);
        // CORRECCIÓN AQUÍ
        estudianteService.actualizar(estudiante);
        return Response.ok(estudiante).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteEstudiante(@PathParam("id") Long id) {
        if (estudianteService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        // CORRECCIÓN AQUÍ
        estudianteService.eliminar(id);
        return Response.noContent().build();
    }
}