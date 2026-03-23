package com.weg.projeto_cancela.domain.model;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "historico")
@Schema(name = "RegistroCancela", description = "Registro de eventos de entrada ou saida na cancela.")
public class RegistroCancela {

    @Id
    @Schema(description = "Identificador do registro.", example = "67dfec8a9b0d0b4c5d2e8f10")
    private String id;
    @Schema(description = "Tipo do evento registrado.", example = "entrada", allowableValues = {"entrada", "saida"})
    private String evento;
    @Schema(description = "Data original do evento em formato ISO.", example = "2026-03-16")
    private String data;

    @Field("data_formatada")
    @Schema(description = "Data formatada para exibicao.", example = "16/03/2026")
    private String dataFormatada;
    @Schema(description = "Hora do evento no formato 24 horas.", example = "14", minimum = "0", maximum = "23")
    private Integer hora;

    public RegistroCancela() {
    }

    public RegistroCancela(String id, String evento, String data, String dataFormatada, Integer hora) {
        this.id = id;
        this.evento = evento;
        this.data = data;
        this.dataFormatada = dataFormatada;
        this.hora = hora;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDataFormatada() {
        return dataFormatada;
    }

    public void setDataFormatada(String dataFormatada) {
        this.dataFormatada = dataFormatada;
    }

    public Integer getHora() {
        return hora;
    }

    public void setHora(Integer hora) {
        this.hora = hora;
    }
}
