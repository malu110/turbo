package br.unitins.tp1.resource;

import br.unitins.tp1.dto.AuthRequestDTO;
import br.unitins.tp1.service.AuthService;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.annotation.security.RolesAllowed;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class AuthResource {

    @Inject
    AuthService service;

    @POST
    @Path("/login")
    @PermitAll
    public Response login(@Valid AuthRequestDTO dto) {
        return Response.ok(service.login(dto)).build();
    }
}