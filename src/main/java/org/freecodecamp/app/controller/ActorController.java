package org.freecodecamp.app.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.freecodecamp.app.controller.dto.CreateActorDTO;
import org.freecodecamp.app.controller.dto.UpdateActorDTO;
import org.freecodecamp.app.model.Actor;
import org.freecodecamp.app.service.ActorService;

import java.net.URI;

@Path("/actors")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ActorController {

    @Inject
    ActorService actorService;

    @POST
    public Response createActor(CreateActorDTO actor, @Context UriInfo uriInfo) {
        var entityId = actorService.createActor(actor);
        URI uri = getResourceLocation(uriInfo, entityId);
        return Response.created(uri).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateActor(@PathParam("id") long id, @RequestBody UpdateActorDTO actor) {
        var entity = actorService.updateActor(id, actor);
        return  Response.ok(entity).build();
    }


    @GET
    @Path("/{id}")
    public Response getActor(@PathParam("id") long id) {
        return Response.status(Response.Status.OK).entity(actorService.getActor(id)).build();
    }

    @GET
    public Response getAllActors(@QueryParam("page") @DefaultValue("0") Integer page,
                                 @QueryParam("pageSize") @DefaultValue("10") Integer pageSize) {
        var results = actorService.getAllActors(page, pageSize);
        return Response.ok(results).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteActor(@PathParam("id") long id) {
        actorService.deleteActor(id);
        return Response.noContent().build();
    }

    // --- HELPERS ---

    private URI getResourceLocation(UriInfo uriInfo, long entityId) {
        return uriInfo.getBaseUriBuilder().path(ActorController.class)
                .path(ActorController.class, "getActor")
                .build(entityId);
    }
}
