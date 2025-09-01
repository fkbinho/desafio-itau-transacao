package com.fkleber.desafio_transacao.controller;

import com.fkleber.desafio_transacao.dto.EstatisticasResponseDTO;
import com.fkleber.desafio_transacao.repository.TransacaoRepository;
import com.fkleber.desafio_transacao.service.EstatisticasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller REST que expõe o endpoint das Estatisticas.
 *
 * Endpoint implementado conforme especificação do desafio:
 * GET /estatisticas: Retorna as estatísticas das transações nos últimos 60 segundos
 *  - Parâmetro opcional: intervaloBusca (em segundos) para definir o período de busca
 *  - Resposta: JSON com sum, avg, max, min, count
 *  - Código HTTP 200 OK
 *  - Exemplo de resposta:
 *  {
 *   "sum": 1000.0,
 *   "avg": 100.0,
 *   "max": 200.0,
 *   "min": 50.0,
 *   "count": 10
 *   }
 *  - Se não houver transações no período, retorna zeros em todos os campos
 */
@RestController
@RequestMapping
@RequiredArgsConstructor
@Slf4j
public class EstatisticasController {
    private final EstatisticasService estatisticasService;

    /**
     * GET /estatistica - Calcula estatísticas dos últimos 60 segundos
     *
     * Retorna sempre 200 OK com as estatísticas calculadas.
     * Se não houver transações recentes, todos os valores são 0.
     */
    @GetMapping("/estatistica")
    @Operation(summary = "Calcula estatísticas das transações",
            description = "Retorna estatísticas (count, sum, avg, min, max) das transações dos últimos 60 segundos")
    @ApiResponse(responseCode = "200", description = "Estatísticas calculadas com sucesso")
    public ResponseEntity<EstatisticasResponseDTO> obterEstatisticas(
            @RequestParam(value = "intervaloBusca", required = false, defaultValue = "60") long intervaloBusca) {
        log.debug("Recebendo requisição GET para calcular estatísticas");

        EstatisticasResponseDTO estatisticasDto = estatisticasService.obterEstatisticas(intervaloBusca);

        log.debug("Retornando estatísticas: {}", estatisticasDto);
        return ResponseEntity.ok(estatisticasDto);
    }
}
