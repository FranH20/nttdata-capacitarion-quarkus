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
public class QueryParamsExceptionMapper implements ExceptionMapper<QueryParamsException> {

    @Context
    UriInfo uriInfo;

    @Inject
    Logger logger;

    @Override
    public Response toResponse(QueryParamsException exception) {
        logger.error("Query param error: " + exception.getMessage(), exception);

        ErrorResponse errorResponse = ErrorResponse.of(
                "BAD_REQUEST",
                exception.getMessage(),
                Response.Status.BAD_REQUEST.getStatusCode(),
                uriInfo.getPath()
        );

        return Response
                .status(Response.Status.BAD_REQUEST)
                .entity(errorResponse)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
