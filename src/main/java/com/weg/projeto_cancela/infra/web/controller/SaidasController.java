package com.weg.projeto_cancela.infra.web.controller;

import com.weg.projeto_cancela.application.service.SaidasService;
import com.weg.projeto_cancela.domain.model.RegistroCancela;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/saidas")
@CrossOrigin(origins = "*")
@Tag(name = "Saidas", description = "Endpoints relacionados a saidas de veiculos na cancela.")
public class SaidasController {
    private static final String REGISTRO_EXAMPLE = """
            [
              {
                "id": "67dfed9c0b1d1c5d6e3f9011",
                "evento": "saida",
                "data": "2026-03-16",
                "dataFormatada": "16/03/2026",
                "hora": 18
              }
            ]
            """;

    private SaidasService service;

    public SaidasController(SaidasService service){
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todas as saidas", description = "Retorna todos os registros de saida.")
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
                    description = "Erro interno ao consultar saidas",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getSaidas(){
        return service.buscarSaidas();
    }

    @GetMapping("/hoje")
    @Operation(summary = "Listar saidas de hoje", description = "Retorna saidas registradas no dia atual.")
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
                    description = "Erro interno ao consultar saidas de hoje",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getSaidasHoje(){ return service.ListarSaidasHoje(); }

    @GetMapping("/ontem")
    @Operation(summary = "Listar saidas de ontem", description = "Retorna saidas registradas no dia anterior.")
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
                    description = "Erro interno ao consultar saidas de ontem",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getSaidasOntem(){
        return service.listarSaidasOntem();
    }

    @GetMapping("/semana")
    @Operation(summary = "Listar saidas da semana", description = "Retorna saidas registradas nos ultimos 7 dias.")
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
                    description = "Erro interno ao consultar saidas da semana",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getSaidasSemana(){
        return service.listarSaidasSemana();
    }

    @GetMapping("/passada")
    @Operation(summary = "Listar saidas da semana passada", description = "Retorna saidas registradas na semana anterior.")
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
                    description = "Erro interno ao consultar saidas da semana passada",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getSaidasPassada(){
        return service.listarSaidasPassada();
    }
}
