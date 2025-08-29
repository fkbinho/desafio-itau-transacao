package com.fkleber.desafio_transacao.service;

import com.fkleber.desafio_transacao.dto.TransacaoRequestDTO;
import com.fkleber.desafio_transacao.entity.TransacaoEntity;
import com.fkleber.desafio_transacao.repository.TransacaoRepository;
import com.fkleber.desafio_transacao.service.exceptions.UnprocessableEntityException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * Serviço responsável pela lógica de negócio das transações
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TransacaoService {
    private final TransacaoRepository transacaoRepository;

    /**
     * Processa uma nova transação, aplicando todas as validações de negócio.
     *
     * Validações aplicadas:
     * 1. Valor não pode ser negativo (já validado no DTO)
     * 2. Transação não pode estar no futuro
     * 3. Data/hora deve estar preenchida (já validado no DTO)
     *
     * @param transacaoDTO dados da transação a ser processada
     * @throws UnprocessableEntityException se a transação for inválida
     */
    public void salvar(TransacaoRequestDTO transacaoDTO) {
        log.info("Processando transação: valor={}, dataHora={}",
                transacaoDTO.getValor(), transacaoDTO.getDataHora());

        if(transacaoDTO.getDataHora().isAfter(OffsetDateTime.now())){
            throw new UnprocessableEntityException("Data/hora da transação não pode ser no futuro");
        }

        if (transacaoDTO.getValor() < 0) {
            log.error("Valor negativo não é permitido");
            throw new UnprocessableEntityException("Valor da transação não pode ser negativo");
        }

        TransacaoEntity transacao = converteDtoParaEntidade(transacaoDTO);
        transacaoRepository.salvar(transacao);

        log.info("Transação processada com sucesso: valor={}", transacao.getValor());
    }

    /**
     * Remove todas as transações armazenadas.
     */
    public void removerTodas() {
        log.info("Iniciando limpeza de todas as transações");
        transacaoRepository.removerTodas();
        log.info("Limpeza concluída com sucesso");
    }

    /**
     * Converte um DTO de transação para a entidade de transação.
     */
    private TransacaoEntity converteDtoParaEntidade(TransacaoRequestDTO transacaoDTO) {
        return new TransacaoEntity(
                transacaoDTO.getValor() != null ? BigDecimal.valueOf(transacaoDTO.getValor()) : null,
                transacaoDTO.getDataHora()
        );
    }
}
