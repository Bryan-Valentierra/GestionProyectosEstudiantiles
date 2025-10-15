package com.mycompany.gestionproyectosestudiantiles.resources;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * Recurso de prueba para verificar la configuración de la API REST.
 * @author Estudiante
 */
@Path("test")
public class JakartaEE10Resource {
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response ping(){
        // Retornamos una respuesta simple en formato JSON
        // para confirmar que el endpoint funciona.
        return Response
                .ok("{\"message\":\"¡Ping exitoso! La API REST está funcionando.\"}")
                .build();
    }
}