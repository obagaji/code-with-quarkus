package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.entity.Person;
import org.acme.service.EntService;
import org.jboss.resteasy.reactive.RestResponse;

import java.util.List;

@Path("/view")
public class ExampleResource {

    @Inject
    GeneratingClass generatingClass;
    @Inject
    EntService entService;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        generatingClass.getPerson();
        return "Hello from Quarkus REST";
    }

    @GET
    @Produces({ MediaType.APPLICATION_JSON})
    @Path("/all/person")
    public RestResponse<List<Person>> allPerson( ) {

        return RestResponse.ok( entService.getAllPerson());
    }
    @POST
    @Consumes({"application/json"})
    @Path("/add")
    public RestResponse<Void> addPersonToDatabase( Person person)
    {
        return RestResponse.ok();
    }
    @GET
    @Produces({MediaType.APPLICATION_JSON})
    @Path("/find/{id}")
    public RestResponse<Person>getUserById(@PathParam("id") Integer id)
    {
        return RestResponse.ok(entService.getPerson(id));
    }
    @DELETE
    @Path("/delete/{id}")
    public RestResponse<Void>deletePerson(@PathParam("id") Integer id)
    {
        entService.deletePerson(id);
        return RestResponse.ok();
    }
}
