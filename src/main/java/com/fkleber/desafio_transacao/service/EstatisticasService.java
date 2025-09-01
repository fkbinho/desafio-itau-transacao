package com.fkleber.desafio_transacao.service;

import com.fkleber.desafio_transacao.dto.EstatisticasResponseDTO;
import com.fkleber.desafio_transacao.entity.TransacaoEntity;
import com.fkleber.desafio_transacao.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

/**
 * Serviço responsável pelo cálculo das estatísticas das transações
 * em um intervalo de tempo específico.
 *
 * Utiliza o repositório de transações para buscar os dados necessários
 * e calcula as estatísticas de forma eficiente.
 *
 * As estatísticas calculadas incluem:
 * - Count (contagem)
 * - Sum (soma)
 * - Avg (média)
 * - Min (mínimo)
 * - Max (máximo)
 *
 * Se não houver transações no período, retorna estatísticas zeradas.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EstatisticasService {
    private final TransacaoRepository transacaoRepository;

    /**
     * Calcula estatísticas das transações em determinado intervalo de tempo (60seg padrão).
     *
     * Utiliza DoubleSummaryStatistics do Java 8+ para calcular
     * todas as estatísticas de forma eficiente em uma única passada.
     *
     * Se não houver transações recentes, retorna estatísticas zeradas.
     * @param intervaloBusca intervalo em segundos
     * @return estatísticas calculadas
     */
    public EstatisticasResponseDTO obterEstatisticas(long intervaloBusca) {
        log.debug("Iniciando cálculo de estatísticas");

        List<TransacaoEntity> transacoes = transacaoRepository.buscarTransacoesPorPeriodo(intervaloBusca);

        if (transacoes.isEmpty()) {
            log.debug("Nenhuma transação recente encontrada, retornando estatísticas vazias");
            return EstatisticasResponseDTO.vazia();
        }

        DoubleSummaryStatistics estatisticasTransacoes = transacoes.stream()
                .mapToDouble(TransacaoEntity::getValor)
                .summaryStatistics();

        EstatisticasResponseDTO estatisticasDto = new EstatisticasResponseDTO(
                estatisticasTransacoes.getCount(),
                estatisticasTransacoes.getSum(),
                estatisticasTransacoes.getAverage(),
                estatisticasTransacoes.getMin(),
                estatisticasTransacoes.getMax()
        );

        log.info("Estatísticas calculadas: count={}, sum={}, avg={}, min={}, max={}",
                estatisticasDto.getCount(), estatisticasDto.getSum(), estatisticasDto.getAvg(),
                estatisticasDto.getMin(), estatisticasDto.getMax());

        return estatisticasDto;
    }
}
