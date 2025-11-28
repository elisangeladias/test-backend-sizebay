package com.sizebay.elis.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TransacaoRequest {

    private final int valor;
    private final String tipo;
    private final String descricao;

    public TransacaoRequest(
            @JsonProperty("valor") int valor,
            @JsonProperty("tipo") String tipo,
            @JsonProperty("descricao") String descricao
    ) {
        this.valor = valor;
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public int getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }
}
