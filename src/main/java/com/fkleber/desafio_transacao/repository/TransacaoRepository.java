package com.fkleber.desafio_transacao.repository;

import com.fkleber.desafio_transacao.entity.TransacaoEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository para gerenciar transações em memória
 */
@Slf4j
@Repository
public class TransacaoRepository {
    private final List<TransacaoEntity> transacoes = new ArrayList<>();

    /**
     * Salva uma transação na memória
     * @param transacao a transação a ser salva
     */
    public void salvar(TransacaoEntity transacao) {
        transacoes.add(transacao);
        log.info("Transação salva: {}", transacao);
    }

    /**
     * Remove todas as transações da memória
     */
    public void removerTodas() {
        transacoes.clear();
        log.info("Todas as transações foram removidas");
    }

    /**
     * Busca transações dentro de um período específico
     */
    public List<TransacaoEntity> buscarTransacoesPorPeriodo(long intervaloBusca) {
        OffsetDateTime limite = OffsetDateTime.now().minusSeconds(intervaloBusca);

        log.info("Buscando transações após: {}", limite);
        return transacoes.stream()
                .filter(transacao -> transacao.getDataHora().isAfter(limite)
                        && transacao.getDataHora().isBefore(OffsetDateTime.now()))
                .toList();
    }
}
