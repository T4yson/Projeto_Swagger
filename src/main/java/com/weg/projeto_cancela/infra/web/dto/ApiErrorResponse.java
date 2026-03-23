package com.weg.projeto_cancela.infra.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ApiErrorResponse", description = "Estrutura padrao para erros retornados pela API.")
public record ApiErrorResponse(
        @Schema(description = "Data e hora do erro em formato ISO-8601.", example = "2026-03-23T14:30:00")
        String timestamp,
        @Schema(description = "Codigo HTTP retornado.", example = "500")
        Integer status,
        @Schema(description = "Descricao resumida do erro.", example = "Internal Server Error")
        String error,
        @Schema(description = "Mensagem detalhando a falha.", example = "Erro ao consultar registros da cancela.")
        String message,
        @Schema(description = "Caminho da requisicao que gerou o erro.", example = "/api/entradas")
        String path
) {
}
