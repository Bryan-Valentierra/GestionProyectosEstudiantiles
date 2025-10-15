package com.mycompany.gestionproyectosestudiantiles.rest;

import com.mycompany.gestionproyectosestudiantiles.model.Actividad;
import com.mycompany.gestionproyectosestudiantiles.service.ActividadService;
import java.util.List;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/actividades")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ActividadResource {

    private ActividadService actividadService = new ActividadService();

    @GET
    public List<Actividad> getActividades() {
        return actividadService.listar();
    }

    @GET
    @Path("/{id}")
    public Response getActividad(@PathParam("id") Long id) {
        Actividad actividad = actividadService.obtenerPorId(id);
        if (actividad == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(actividad).build();
    }

    @POST
    public Response addActividad(Actividad actividad) {
        Actividad nuevaActividad = actividadService.crear(actividad);
        return Response.status(Response.Status.CREATED).entity(nuevaActividad).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response updateActividad(@PathParam("id") Long id, Actividad actividad) {
        if (actividadService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        actividad.setId_actividad(id);
        actividadService.actualizar(actividad);
        return Response.ok(actividad).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteActividad(@PathParam("id") Long id) {
        if (actividadService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        actividadService.eliminar(id);
        return Response.noContent().build();
    }
}