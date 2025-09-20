package nttdata.franh.v1.proxy;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import nttdata.franh.v1.exception.ApiProxyException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

@ApplicationScoped
public class ProxyExchangeService {

    @Inject
    Logger logger;

    @Inject
    @RestClient
    ExchangeApiProxy exchangeApiProxy;

    public ExchangeProxyResponse fetchExchangeRate() {
        try {
            ExchangeProxyResponse response = exchangeApiProxy.getExchangeRateToday();
            if (response == null) {
                throw new ApiProxyException("Received null response from external API");
            }
            return response;
        } catch (Exception e) {
            logger.error("Error fetching exchange rate from external API: " + e.getMessage());
            throw new ApiProxyException("Error fetching exchange rate from external API", e);
        }
    }

}
