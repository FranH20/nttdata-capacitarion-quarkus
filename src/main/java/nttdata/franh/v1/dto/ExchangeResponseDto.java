package nttdata.franh.v1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ExchangeResponseDto(
        @JsonProperty("fecha")
        String fecha,
        @JsonProperty("sunat")
        String sunat,
        @JsonProperty("compra")
        String compra,
        @JsonProperty("venta")
        String venta,
        @JsonProperty("userInformation")
        ExchangeDto exchangeDto
) {
}
