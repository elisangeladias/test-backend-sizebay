package com.sizebay.elis.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transacoes")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer valor;

    private String tipo;

    private String descricao;

    @Column(name = "realizada_em")
    private LocalDateTime realizadaEm;

    @Column(name = "cliente_id")
    private Integer clienteId;  // substitui ManyToOne

    // getters e setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getValor() { return valor; }
    public void setValor(Integer valor) { this.valor = valor; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDateTime getRealizadaEm() { return realizadaEm; }
    public void setRealizadaEm(LocalDateTime realizadaEm) { this.realizadaEm = realizadaEm; }

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }
}
