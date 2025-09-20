package nttdata.franh.v1.mapper;

import nttdata.franh.v1.dto.ExchangeDto;
import nttdata.franh.v1.dto.ExchangeResponseDto;
import nttdata.franh.v1.model.Exchange;
import nttdata.franh.v1.proxy.ExchangeProxyResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "cdi")
public interface ExchangeMapper {

    ExchangeMapper INSTANCE = Mappers.getMapper(ExchangeMapper.class);

    @Mapping(source = "proxyResponse.fecha", target = "fecha")
    @Mapping(source = "proxyResponse.sunat", target = "sunat")
    @Mapping(source = "proxyResponse.compra", target = "compra")
    @Mapping(source = "proxyResponse.venta", target = "venta")
    @Mapping(source = "exchange", target = "exchangeDto")
    ExchangeResponseDto fromProxyResponseAndExchange(ExchangeProxyResponse proxyResponse, Exchange exchange);

}
