package com.mycompany.gestionproyectosestudiantiles.rest;

import com.mycompany.gestionproyectosestudiantiles.model.Entregable;
import com.mycompany.gestionproyectosestudiantiles.service.EntregableService;
import java.util.List;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/entregables")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EntregableResource {

    private EntregableService entregableService = new EntregableService();

    @GET
    public List<Entregable> getEntregables() {
        return entregableService.listar();
    }

    @GET
    @Path("/{id}")
    public Response getEntregable(@PathParam("id") Long id) {
        Entregable entregable = entregableService.obtenerPorId(id);
        if (entregable == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(entregable).build();
    }

    @POST
    public Response addEntregable(Entregable entregable) {
        Entregable nuevoEntregable = entregableService.crear(entregable);
        return Response.status(Response.Status.CREATED).entity(nuevoEntregable).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response updateEntregable(@PathParam("id") Long id, Entregable entregable) {
        if (entregableService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        entregable.setId_entregable(id);
        entregableService.actualizar(entregable);
        return Response.ok(entregable).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteEntregable(@PathParam("id") Long id) {
        if (entregableService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        entregableService.eliminar(id);
        return Response.noContent().build();
    }
}