package nttdata.franh.v1.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import nttdata.franh.v1.exception.RequestLimitExceededException;
import nttdata.franh.v1.model.Exchange;
import nttdata.franh.v1.repository.ExchangeRepository;
import org.jboss.logging.Logger;

import java.time.LocalDate;

@ApplicationScoped
public class RequestLimitService {

    private static final int MAX_REQUESTS_PER_DAY = 10;

    @Inject
    Logger logger;

    @Inject
    ExchangeRepository exchangeRepository;

    @Transactional(Transactional.TxType.REQUIRED)
    public Exchange getOrCreateUserExchange(String dni) {
        LocalDate now = LocalDate.now();
        Exchange exchange = exchangeRepository.find("dni = ?1 and dateTime = ?2", dni, now).firstResult();

        if (exchange == null) {
            exchange = createNewExchange(dni, now);
            logger.info("New record created for the DNI: " + dni);
        }

        return exchange;
    }

    public void validateRequestLimit(Exchange exchange) {
        if (exchange.getRequests() >= MAX_REQUESTS_PER_DAY) {
            logger.error("Request limit exceeded for DNI: " + exchange.getDni());
            throw new RequestLimitExceededException("Maximum " + MAX_REQUESTS_PER_DAY + " requests per day exceeded");
        }
    }

    @Transactional(Transactional.TxType.REQUIRED)
    public void incrementRequestCount(Exchange exchange) {
        exchange.setRequests(exchange.getRequests() + 1);
        exchangeRepository.getEntityManager().merge(exchange);
        logger.info("Request count updated for the DNI: " + exchange.getDni());
    }

    private Exchange createNewExchange(String dni, LocalDate date) {
        Exchange exchange = new Exchange();
        exchange.setDni(dni);
        exchange.setRequests(0);
        exchange.setDateTime(date);
        exchangeRepository.persist(exchange);
        return exchange;
    }
}
