package nttdata.franh.v1.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import nttdata.franh.v1.dto.ExchangeResponseDto;
import nttdata.franh.v1.mapper.ExchangeMapper;
import nttdata.franh.v1.model.Exchange;
import nttdata.franh.v1.proxy.ExchangeProxyResponse;
import nttdata.franh.v1.proxy.ProxyExchangeService;

@ApplicationScoped
public class ExchangeServiceImpl implements ExchangeService {

    @Inject
    RequestLimitService requestLimitService;

    @Inject
    ProxyExchangeService proxyExchangeService;

    @Override
    public ExchangeResponseDto getExchangeRateToday(String dni) {
        Exchange exchange = requestLimitService.getOrCreateUserExchange(dni);
        requestLimitService.validateRequestLimit(exchange);

        ExchangeProxyResponse response = proxyExchangeService.fetchExchangeRate();
        requestLimitService.incrementRequestCount(exchange);

        return ExchangeMapper.INSTANCE.fromProxyResponseAndExchange(response, exchange);
    }

}
