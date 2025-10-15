package com.mycompany.gestionproyectosestudiantiles.rest;

import com.mycompany.gestionproyectosestudiantiles.model.Docente;
import com.mycompany.gestionproyectosestudiantiles.service.DocenteService;
import java.util.List;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/docentes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DocenteResource {
    
    private DocenteService docenteService = new DocenteService();

    @GET
    public List<Docente> getDocentes() {
        return docenteService.listar();
    }
    
    @GET
    @Path("/{id}")
    public Response getDocente(@PathParam("id") Long id) {
        Docente docente = docenteService.obtenerPorId(id);
        if (docente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(docente).build();
    }

    @POST
    public Response addDocente(Docente docente) {
        Docente nuevoDocente = docenteService.crear(docente);
        return Response.status(Response.Status.CREATED).entity(nuevoDocente).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateDocente(@PathParam("id") Long id, Docente docente) {
        if (docenteService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        docente.setId_docente(id);
        docenteService.actualizar(docente);
        return Response.ok(docente).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteDocente(@PathParam("id") Long id) {
        if (docenteService.obtenerPorId(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        docenteService.eliminar(id);
        return Response.noContent().build();
    }
}