package mx.taller.cuentas_api.exception.mapper;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import mx.taller.cuentas_api.dto.ErrorDto;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.ReglaNegocioException;

@Provider
public class ReglaNegocioExceptionMapper
        implements ExceptionMapper<ReglaNegocioException> {

    @Override
    public Response toResponse(
            ReglaNegocioException exception) {

        if (exception instanceof DatoInvalidoException) {

            ErrorDto errorDto = new ErrorDto(
                "DATO_INVALIDO",
                exception.getMessage()
            );

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(errorDto)
                    .build();
        }

        ErrorDto errorDto = new ErrorDto(
            ErrorDto.codigoDe(exception),
            exception.getMessage()
        );

        return Response.status(Response.Status.CONFLICT)
                .entity(errorDto)
                .build();
    }
}