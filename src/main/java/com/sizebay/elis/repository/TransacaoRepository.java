package com.sizebay.elis.repository;

import com.sizebay.elis.model.Cliente;
import com.sizebay.elis.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findTop10ByClienteIdOrderByRealizadaEmDesc(Integer clienteId);
}

