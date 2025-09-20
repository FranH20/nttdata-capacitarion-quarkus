package nttdata.franh.v1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record ExchangeDto(
        @JsonProperty("dni")
        String dni,
        @JsonProperty("consultas")
        Integer requests,
        @JsonProperty("fecha")
        String dateTime
) {
}
