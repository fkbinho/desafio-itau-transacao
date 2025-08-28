package com.fkleber.desafio_transacao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * Modelo que representa uma transação
 * Contém valor e data/hora da transação
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransacaoEntity {
    private BigDecimal valor;
    private OffsetDateTime dataHora;
}
