package nttdata.franh.v1.exception;

import jakarta.inject.Inject;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import nttdata.franh.v1.dto.ErrorResponse;
import org.jboss.logging.Logger;

@Provider
public class ApiProxyExceptionMapper implements ExceptionMapper<ApiProxyException> {

    @Context
    UriInfo uriInfo;

    @Inject
    Logger logger;

    @Override
    public Response toResponse(ApiProxyException exception) {
        logger.error("External API error: " + exception.getMessage(), exception);

        ErrorResponse errorResponse = ErrorResponse.of(
                "EXTERNAL_API_ERROR",
                "Service temporarily unavailable. Please try again later.",
                Response.Status.SERVICE_UNAVAILABLE.getStatusCode(),
                uriInfo.getPath()
        );

        return Response
                .status(Response.Status.SERVICE_UNAVAILABLE)
                .entity(errorResponse)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
