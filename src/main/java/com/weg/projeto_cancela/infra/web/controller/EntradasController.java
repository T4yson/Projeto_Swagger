package com.weg.projeto_cancela.infra.web.controller;

import com.weg.projeto_cancela.application.service.RelatorioService;
import com.weg.projeto_cancela.domain.model.RegistroCancela;
import com.weg.projeto_cancela.application.service.EntradasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entradas")
@CrossOrigin(origins = "*")
@Tag(name = "Entradas", description = "Endpoints relacionados a entradas de veiculos na cancela.")
public class EntradasController {
    private static final String REGISTRO_EXAMPLE = """
            [
              {
                "id": "67dfec8a9b0d0b4c5d2e8f10",
                "evento": "entrada",
                "data": "2026-03-16",
                "dataFormatada": "16/03/2026",
                "hora": 14
              }
            ]
            """;

    private final EntradasService service;
    private final RelatorioService relatorioService;

    public EntradasController(EntradasService service, RelatorioService relatorioService){
        this.service = service;
        this.relatorioService = relatorioService;
    }

    @GetMapping
    @Operation(summary = "Listar todas as entradas", description = "Retorna todos os registros de entrada.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RegistroCancela.class)),
                            examples = @ExampleObject(value = REGISTRO_EXAMPLE)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao consultar entradas",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradas(){
        return service.buscarEntradas();
    }

    @GetMapping("/botao")
    @Operation(summary = "Listar entradas por botao", description = "Retorna entradas abertas por acionamento manual.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RegistroCancela.class)),
                            examples = @ExampleObject(value = REGISTRO_EXAMPLE)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao consultar entradas por botao",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getAberturasBotao(){
        return service.buscarAberturasPorBotao();
    }

    @GetMapping("/vagas")
    @Operation(summary = "Consultar vagas disponiveis", description = "Calcula o numero de vagas livres no momento.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Quantidade retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(type = "integer", example = "127")
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao calcular vagas disponiveis",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public int getVagas(){
        return service.calcularVagasDisponiveis();
    }

    @GetMapping("/hoje")
    @Operation(summary = "Listar entradas de hoje", description = "Retorna entradas registradas no dia atual.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RegistroCancela.class)),
                            examples = @ExampleObject(value = REGISTRO_EXAMPLE)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao consultar entradas de hoje",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getResumoDia(){
        return service.ListarEntradasHoje();
    }

    @GetMapping("/ontem")
    @Operation(summary = "Listar entradas de ontem", description = "Retorna entradas registradas no dia anterior.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RegistroCancela.class)),
                            examples = @ExampleObject(value = REGISTRO_EXAMPLE)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao consultar entradas de ontem",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradasOntem(){
        return service.listarEntradasOntem();
    }

    @GetMapping("/semana")
    @Operation(summary = "Listar entradas da semana", description = "Retorna entradas registradas nos ultimos 7 dias.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RegistroCancela.class)),
                            examples = @ExampleObject(value = REGISTRO_EXAMPLE)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao consultar entradas da semana",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradasSemana(){
        return service.listarEntradasSemana();
    }

    @GetMapping("/semanapassada")
    @Operation(summary = "Listar entradas da semana passada", description = "Retorna entradas registradas na semana anterior.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = RegistroCancela.class)),
                            examples = @ExampleObject(value = REGISTRO_EXAMPLE)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao consultar entradas da semana passada",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradasPassada(){
        return service.listarEntradasPassada();
    }

    @GetMapping(value = "/relatorio/excel", produces = "text/csv")
    @Operation(summary = "Baixar relatorio CSV", description = "Gera e retorna o relatorio de entradas em formato CSV.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Arquivo CSV retornado com sucesso",
                    content = @Content(
                            mediaType = "text/csv",
                            schema = @Schema(type = "string"),
                            examples = @ExampleObject(
                                    value = "id,evento,data,dataFormatada,hora\n67dfec8a9b0d0b4c5d2e8f10,entrada,2026-03-16,16/03/2026,14"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno ao gerar o relatorio CSV",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public ResponseEntity<String> baixarExel(){
        String conteudo = relatorioService.gerarRelatorio();

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=relatorio_cancela.csv");
        headers.add(HttpHeaders.CONTENT_TYPE, "text/csv; charset=UTF-8");

        return ResponseEntity.ok()
                .headers(headers)
                .body(conteudo);
    }

}
