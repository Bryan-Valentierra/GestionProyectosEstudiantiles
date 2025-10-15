package com.mycompany.gestionproyectosestudiantiles.rest;

import com.mycompany.gestionproyectosestudiantiles.model.Proyecto;
import com.mycompany.gestionproyectosestudiantiles.service.ProyectoService;
import java.util.List;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/proyectos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProyectoResource {
    
    private ProyectoService proyectoService = new ProyectoService();

    @GET
    public List<Proyecto> getProyectos() {
        return proyectoService.listar();
    }
    
    @GET
    @Path("/{id}")
    public Response getProyecto(@PathParam("id") Long id) {
        Proyecto proyecto = proyectoService.obtenerPorId(id);
        if (proyecto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(proyecto).build();
    }

    @POST
    public Response addProyecto(Proyecto proyecto) {
        Proyecto nuevoProyecto = proyectoService.crear(proyecto);
        return Response.status(Response.Status.CREATED).entity(nuevoProyecto).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateProyecto(@PathParam("id") Long id, Proyecto proyecto) {
        if (proyectoService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        proyecto.setId_proyecto(id);
        proyectoService.actualizar(proyecto);
        return Response.ok(proyecto).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteProyecto(@PathParam("id") Long id) {
        if (proyectoService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        proyectoService.eliminar(id);
        return Response.noContent().build();
    }
}