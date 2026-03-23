package com.weg.projeto_cancela.infra.web.controller.turno;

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
@RequestMapping("/api/turno/saidas")
@CrossOrigin(origins = "*")
@Tag(name = "Saidas por turno", description = "Endpoints de saidas filtradas por turno.")
public class SaidasTurnoController {
    private static final String REGISTRO_EXAMPLE = """
            [
              {
                "id": "67dfed9c0b1d1c5d6e3f9011",
                "evento": "saida",
                "data": "2026-03-16",
                "dataFormatada": "16/03/2026",
                "hora": 22
              }
            ]
            """;

    private SaidasService service;

    public SaidasTurnoController(SaidasService service){
        this.service = service;
    }

    @GetMapping("/primeiro")
    @Operation(summary = "Saidas do primeiro turno", description = "Retorna saidas do primeiro turno.")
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
                    description = "Erro interno ao consultar saidas do primeiro turno",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradaPrimeiroTurno(){
        return service.buscarSaidasTurno(1);
    }

    @GetMapping("/segundo")
    @Operation(summary = "Saidas do segundo turno", description = "Retorna saidas do segundo turno.")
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
                    description = "Erro interno ao consultar saidas do segundo turno",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradaSegundoTurno(){
        return service.buscarSaidasTurno(2);
    }

    @GetMapping("/terceiro")
    @Operation(summary = "Saidas do terceiro turno", description = "Retorna saidas do terceiro turno.")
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
                    description = "Erro interno ao consultar saidas do terceiro turno",
                    content = @Content(schema = @Schema(implementation = com.weg.projeto_cancela.infra.web.dto.ApiErrorResponse.class))
            )
    })
    public List<RegistroCancela> getEntradaTerceiroTurno(){
        return service.buscarSaidasTurno(3);
    }

}
