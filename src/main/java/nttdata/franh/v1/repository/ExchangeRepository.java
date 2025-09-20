package nttdata.franh.v1.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import nttdata.franh.v1.model.Exchange;

@ApplicationScoped
public class ExchangeRepository implements PanacheRepository<Exchange> {

}
