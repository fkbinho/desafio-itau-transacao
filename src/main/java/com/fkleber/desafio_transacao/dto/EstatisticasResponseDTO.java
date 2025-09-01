package com.fkleber.desafio_transacao.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para retornar estatísticas das transações
 *
 * Representa exatamente o JSON que será retornado no endpoint GET /estatistica:
 * {
 *   "count": 10,
 *   "sum": 1234.56,
 *   "avg": 123.456,
 *   "min": 12.34,
 *   "max": 123.56
 * }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstatisticasResponseDTO {
    private Long count;
    private Double sum;
    private Double avg;
    private Double min;
    private Double max;

    public static EstatisticasResponseDTO vazia() {
        return new EstatisticasResponseDTO(0L, 0.0, 0.0, 0.0, 0.0);
    }
}
