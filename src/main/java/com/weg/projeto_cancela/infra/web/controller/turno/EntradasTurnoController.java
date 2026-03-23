package com.weg.projeto_cancela.infra.web.controller.turno;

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
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/turno/entradas")
@CrossOrigin(origins = "*")
@Tag(name = "Entradas por turno", description = "Endpoints de entradas filtradas por turno.")
public class EntradasTurnoController {
    private static final String REGISTRO_EXAMPLE = """
            [
              {
                "id": "67dfec8a9b0d0b4c5d2e8f10",
                "evento": "entrada",
                "data": "2026-03-16",
                "dataFormatada": "16/03/2026",
                "hora": 6
              }
            ]
            """;

    private EntradasService service;

    public EntradasTurnoController(EntradasService service){
        this.service = service;
    }

    @GetMapping("/primeiro")
    @Operation(summary = "Entradas do primeiro turno", description = "Retorna entradas do primeiro turno.")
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
                    description = "Erro interno ao consultar entradas do primeiro turno",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradaPrimeiroTurno(){
        return service.buscarEntradasTurno(1);
    }

    @GetMapping("/segundo")
    @Operation(summary = "Entradas do segundo turno", description = "Retorna entradas do segundo turno.")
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
                    description = "Erro interno ao consultar entradas do segundo turno",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradaSegundoTurno(){
        return service.buscarEntradasTurno(2);
    }

    @GetMapping("/terceiro")
    @Operation(summary = "Entradas do terceiro turno", description = "Retorna entradas do terceiro turno.")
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
                    description = "Erro interno ao consultar entradas do terceiro turno",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradaTerceiroTurno(){
        return service.buscarEntradasTurno(3);
    }
}
