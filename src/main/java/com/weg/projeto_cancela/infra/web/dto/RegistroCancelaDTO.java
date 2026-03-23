package com.weg.projeto_cancela.infra.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "RegistroCancelaDTO", description = "DTO simplificado de um registro da cancela.")
public record RegistroCancelaDTO(
        @Schema(description = "Identificador do registro.", example = "67dfec8a9b0d0b4c5d2e8f10")
        String id,
        @Schema(description = "Tipo do evento.", example = "entrada")
        String evento,
        @Schema(description = "Data original do evento em formato ISO.", example = "2026-03-16")
        String data
) {
}
