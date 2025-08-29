package com.fkleber.desafio_transacao.controller;

import com.fkleber.desafio_transacao.dto.TransacaoRequestDTO;
import com.fkleber.desafio_transacao.service.TransacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller REST que expõe os endpoints da API de transações.
 *
 * Endpoints implementados conforme especificação do desafio:
 * - POST /transacao - Recebe uma nova transação
 * - DELETE /transacao - Remove todas as transações
 */
@RestController
@RequestMapping
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Transações", description = "API para gerenciamento de transações financeiras")
public class TransacaoController {
    private final TransacaoService transacaoService;

    /**
     * POST /transacao - Recebe uma nova transação
     *
     * Aceita transações válidas e retorna:
     * - 201 Created: transação aceita e processada
     * - 422 Unprocessable Entity: transação inválida (ex: data no futuro)
     * - 400 Bad Request: JSON malformado ou validação falhou
     */
    @PostMapping("/transacao")
    @Operation(summary = "Registra uma nova transação",
            description = "Recebe uma transação com valor e data/hora, aplicando validações de negócio")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Transação aceita e registrada"),
            @ApiResponse(responseCode = "400", description = "Requisição malformada ou dados inválidos"),
            @ApiResponse(responseCode = "422", description = "Transação não aceita por violar regras de negócio")
    })
    public ResponseEntity<Void> salvar(@Valid @RequestBody TransacaoRequestDTO transacaoDTO) {
        log.info("Recebendo transação via POST: {}", transacaoDTO);

        transacaoService.salvar(transacaoDTO);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * DELETE /transacao - Remove todas as transações armazenadas
     *
     * Sempre retorna 200 OK conforme especificação.
     */
    @DeleteMapping("/transacao")
    @Operation(summary = "Remove todas as transações",
            description = "Exclui todas as transações armazenadas na memória")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Todas as transações foram removidas com sucesso"),
    })
    public ResponseEntity<Void> removerTodas() {
        log.info("Recebendo requisição para remover todas as transações via DELETE");
        transacaoService.removerTodas();
        return ResponseEntity.ok().build();
    }
}