package com.sizebay.elis.service;

import com.sizebay.elis.model.Cliente;
import com.sizebay.elis.model.Transacao;

import com.sizebay.elis.repository.ClienteRepository;
import com.sizebay.elis.repository.TransacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final TransacaoRepository transacaoRepository;

    public ClienteService(ClienteRepository clienteRepository, TransacaoRepository transacaoRepository) {
        this.clienteRepository = clienteRepository;
        this.transacaoRepository = transacaoRepository;
    }

    @Transactional
    public Cliente registrarTransacao(Integer clienteId, Integer valor, String tipo, String descricao) {

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new NoSuchElementException("Cliente não encontrado"));

        int novoSaldo = cliente.getSaldo();

        // ---- REGRAS DE NEGÓCIO ----
        if (tipo.equals("c")) {
            novoSaldo += valor;
        } else {
            novoSaldo -= valor;

            if (novoSaldo < -cliente.getLimite()) {
                throw new IllegalStateException("Saldo insuficiente");
            }
        }

        cliente.setSaldo(novoSaldo);

        // Criar transação
        Transacao transacao = new Transacao();
        transacao.setClienteId(cliente.getId());
        transacao.setValor(valor);
        transacao.setTipo(tipo);
        transacao.setDescricao(descricao);
        transacao.setRealizadaEm(LocalDateTime.now().truncatedTo(ChronoUnit.MICROS));

        transacaoRepository.save(transacao);
        clienteRepository.save(cliente);

        return cliente;
    }

    public List<Transacao> buscarUltimasTransacoes(Integer clienteId) {

        clienteRepository.findById(clienteId)
                .orElseThrow(() -> new NoSuchElementException("Cliente não encontrado"));

        return transacaoRepository
                .findTop10ByClienteIdOrderByRealizadaEmDesc(clienteId);
    }

    public Cliente buscarCliente(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cliente não encontrado"));
    }
}
