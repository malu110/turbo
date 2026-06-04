package br.unitins.tp1.resource;

import br.unitins.tp1.dto.MarcaDTO;
import br.unitins.tp1.service.MarcaService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.annotation.security.RolesAllowed;

@Path("/marcas")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class MarcaResource {

    @Inject
    MarcaService service;

    @GET
    public Response listar(@QueryParam("nome") String nome) {
        return Response.ok(service.listar(nome)).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        var marca = service.buscarPorId(id);
        if (marca == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(marca).build();
    }

    @POST
    public Response criar(@Valid MarcaDTO dto) {
        return Response.status(Response.Status.CREATED).entity(service.criar(dto)).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, @Valid MarcaDTO dto) {
        var marca = service.atualizar(id, dto);
        if (marca == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(marca).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        if (!service.deletar(id)) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}