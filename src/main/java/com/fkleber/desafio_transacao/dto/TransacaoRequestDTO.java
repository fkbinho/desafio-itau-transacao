package com.fkleber.desafio_transacao.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

/**
 * DTO (Data Transfer Object) para receber transações via API.
 *
 * Este DTO representa exatamente o JSON que será recebido no endpoint POST /transacao:
 * {
 *   "valor": 123.45,
 *   "dataHora": "2020-08-07T12:34:56.789-03:00"
 * }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransacaoRequestDTO {

    @NotNull(message = "O valor da transação é obrigatório")
    private Double valor;

    @NotNull(message = "A data/hora da transação é obrigatória")
    private OffsetDateTime dataHora;
}
