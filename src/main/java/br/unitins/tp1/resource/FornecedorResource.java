package br.unitins.tp1.resource;

import br.unitins.tp1.dto.FornecedorDTO;
import br.unitins.tp1.service.FornecedorService;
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

@Path("/fornecedores")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class FornecedorResource {

    @Inject
    FornecedorService service;

    @GET
    public Response listar(@QueryParam("razaoSocial") String razaoSocial) {
        return Response.ok(service.listar(razaoSocial)).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        var fornecedor = service.buscarPorId(id);
        if (fornecedor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(fornecedor).build();
    }

    @POST
    public Response criar(@Valid FornecedorDTO dto) {
        return Response.status(Response.Status.CREATED).entity(service.criar(dto)).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, @Valid FornecedorDTO dto) {
        var fornecedor = service.atualizar(id, dto);
        if (fornecedor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(fornecedor).build();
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