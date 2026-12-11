package mx.taller.cuentas_api.resource;

import java.net.URI;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import mx.taller.cuentas_api.dto.TarjetaRequestDto;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Tarjeta;
import mx.taller.cuentas_api.service.TarjetaService;

@Component
@Path("/tarjetas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TarjetaResource {

    private final TarjetaService service;

    public TarjetaResource(TarjetaService service) {
        this.service = service;
    }

    @GET
    public List<Tarjeta> listar() {
        return service.listar();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        return Response.ok(service.buscarPorId(id)).build();
    }

    @POST
    public Response crear(TarjetaRequestDto dto,
                          @Context UriInfo uriInfo) {

        if (dto == null) {
            throw new DatoInvalidoException(
                    "Los datos de la tarjeta son obligatorios");
        }

        Tarjeta tarjeta = service.crear(
                dto.getNumero(),
                dto.getTipo(),
                dto.getLimite());

        URI location = uriInfo.getAbsolutePathBuilder()
                .path(tarjeta.getId().toString())
                .build();

        return Response.created(location)
                .entity(tarjeta)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id,
                               TarjetaRequestDto dto) {

        if (dto == null) {
            throw new DatoInvalidoException(
                    "Los datos de la tarjeta son obligatorios");
        }

        Tarjeta tarjeta = service.actualizar(
                id,
                dto.getTipo(),
                dto.getLimite());

        return Response.ok(tarjeta).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        service.eliminar(id);
        return Response.noContent().build();
    }
}