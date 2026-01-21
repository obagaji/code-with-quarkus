package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class ExampleResource {

    @Inject
    GeneratingClass generatingClass;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @GET
    @Produces({ MediaType.APPLICATION_JSON})
    @Path("/all/person")
    public String allPerson( ) {
        return generatingClass.getPerson().getPersonAddress();
    }
}
