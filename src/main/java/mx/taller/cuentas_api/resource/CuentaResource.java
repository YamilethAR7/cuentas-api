package mx.taller.cuentas_api.resource;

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
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mx.taller.cuentas_api.dto.CuentaRequestDto;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.service.CuentaService;

@Component
@Path("/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaResource {

    private final CuentaService cuentaService;

    public CuentaResource(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GET
    public List<Cuenta> listar() {
        return cuentaService.listar();
    }

    @GET
    @Path("/{id}")
    public Cuenta consultar(@PathParam("id") Long id) {
        return cuentaService.consultar(id);
    }

    @POST
    public Response abrir(CuentaRequestDto dto) {

        if (dto == null || dto.getSaldoInicial() == null) {
            throw new DatoInvalidoException(
                "El saldo inicial es obligatorio"
            );
        }

        Cuenta cuenta = cuentaService.abrir(
            dto.getTitular(),
            dto.getSaldoInicial()
        );

        return Response.status(Response.Status.CREATED)
                .entity(cuenta)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Cuenta actualizar(
            @PathParam("id") Long id,
            CuentaRequestDto dto) {

        if (dto == null) {
            throw new DatoInvalidoException(
                "El titular es obligatorio"
            );
        }

        return cuentaService.actualizarTitular(
            id,
            dto.getTitular()
        );
    }

    @DELETE
    @Path("/{id}")
    public Response cerrar(@PathParam("id") Long id) {

        cuentaService.cerrar(id);

        return Response.noContent().build();
    }
}