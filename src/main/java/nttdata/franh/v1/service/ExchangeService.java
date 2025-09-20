package nttdata.franh.v1.service;

import nttdata.franh.v1.dto.ExchangeResponseDto;

public interface ExchangeService {

    ExchangeResponseDto getExchangeRateToday(String dni);
}
