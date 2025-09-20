package nttdata.franh.v1.proxy;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey="e-api")
@Path("/tipo-cambio")
public interface ExchangeApiProxy {

    @GET
    @Path("/today.json")
    ExchangeProxyResponse getExchangeRateToday();

}
