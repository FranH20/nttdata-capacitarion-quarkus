package nttdata.franh.v1.resource;

import io.smallrye.common.constraint.NotNull;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import nttdata.franh.v1.dto.ExchangeResponseDto;
import nttdata.franh.v1.exception.QueryParamsException;
import nttdata.franh.v1.service.ExchangeService;
import org.jboss.logging.Logger;


@Path("/api/v1/exchanges")
public class ExchangeResource {

    @Inject
    Logger logger;

    @Inject
    ExchangeService exchangeService;

    @GET
    @Path("/rate/today")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getExchangeRateToday(@QueryParam("dni") String dni) {
        validationNotNullQueryParams(dni);
        logger.infof("Get exchange rate today called with dni: %s", dni);
        ExchangeResponseDto responseDto = exchangeService.getExchangeRateToday(dni);
        logger.infof("Exchange rate today called with dni: %s", dni);
        return Response.ok(responseDto).build();
    }

    private void validationNotNullQueryParams(String... params) {
        for (String param : params) {
            if (param == null || param.isBlank()) {
                throw new QueryParamsException("Query parameters must not be null or blank");
            }
        }

    }

}
