package nttdata.franh.v1.exception;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import nttdata.franh.v1.dto.ErrorResponse;
import org.jboss.logging.Logger;

@Provider
public class RequestLimitExceptionMapper implements ExceptionMapper<RequestLimitExceededException> {

    @Context
    UriInfo uriInfo;

    @Inject
    Logger logger;

    @Override
    public Response toResponse(RequestLimitExceededException exception) {
        logger.error("Request limit exceeded: " + exception.getMessage());

        ErrorResponse errorResponse = ErrorResponse.of(
                "REQUEST_LIMIT_EXCEEDED",
                exception.getMessage(),
                Response.Status.TOO_MANY_REQUESTS.getStatusCode(),
                uriInfo.getPath()
        );

        return Response
                .status(Response.Status.TOO_MANY_REQUESTS)
                .entity(errorResponse)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
