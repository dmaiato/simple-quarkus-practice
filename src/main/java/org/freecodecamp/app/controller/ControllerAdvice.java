package org.freecodecamp.app.controller;

import jakarta.ws.rs.core.Response;
import org.freecodecamp.app.exception.ActorNotFoundException;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import java.util.Map;

public class ControllerAdvice {

    @ServerExceptionMapper
    public Response mapException(Exception e) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(Map.of("error", "An internal server error occured"))
                .build();
    }

    @ServerExceptionMapper
    public Response mapException(ActorNotFoundException ex) {
        return Response.status(Response.Status.NOT_FOUND).entity(Map.of("error", "Actor not found")).build();
    }

    @ServerExceptionMapper
    public Response mapException(IllegalArgumentException ex) {
        return Response.status(Response.Status.BAD_REQUEST).entity(Map.of("error", "Illegal argument")).build();
    }
}
