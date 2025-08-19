package org.example.api2.resource;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/api2")
@Produces(MediaType.APPLICATION_JSON)
public class Api2Resource {
    @GET
    public String status() {
        return "API-2 rodando";
    }
}

