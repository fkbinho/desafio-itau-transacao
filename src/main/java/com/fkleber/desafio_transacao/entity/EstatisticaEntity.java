package com.fkleber.desafio_transacao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Modelo que representa as estatísticas das transações
 * Contém contagem, soma, média, mínimo e máximo
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstatisticaEntity {
    private long count;
    private BigDecimal sum;
    private BigDecimal avg;
    private BigDecimal min;
    private BigDecimal max;
}
