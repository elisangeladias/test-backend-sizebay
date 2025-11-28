package com.sizebay.elis.controller;

import com.sizebay.elis.model.Cliente;
import com.sizebay.elis.model.Transacao;

import com.sizebay.elis.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
public class ExtratoController {

    private final ClienteService clienteService;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'");

    public ExtratoController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/{id}/extrato")
    public ResponseEntity<?> extrato(@PathVariable Integer id) {

        try {
            Cliente cliente = clienteService.buscarCliente(id);
            List<Transacao> ultimas = clienteService.buscarUltimasTransacoes(id);

            // ----- SALDO -----
            OffsetDateTime agoraUTC = OffsetDateTime.now(ZoneOffset.UTC)
                    .truncatedTo(ChronoUnit.MICROS);

            Map<String, Object> saldo = new HashMap<>();
            saldo.put("total", cliente.getSaldo());
            saldo.put("data_extrato", formatter.format(agoraUTC));
            saldo.put("limite", cliente.getLimite());

            // ----- LISTA DE TRANSAÇÕES -----
            List<Map<String, Object>> listaTransacoes = ultimas.stream()
                    .map(t -> {
                        Map<String, Object> m = new HashMap<>();

                        OffsetDateTime realizada =
                                t.getRealizadaEm()
                                        .atOffset(ZoneOffset.UTC)
                                        .truncatedTo(ChronoUnit.MICROS);

                        m.put("valor", t.getValor());
                        m.put("tipo", t.getTipo());
                        m.put("descricao", t.getDescricao());
                        m.put("realizada_em", formatter.format(realizada));
                        return m;
                    })
                    .collect(Collectors.toList());

            Map<String, Object> resposta = new HashMap<>();
            resposta.put("saldo", saldo);
            resposta.put("ultimas_transacoes", listaTransacoes);

            return ResponseEntity.ok(resposta);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(404).body("Cliente não encontrado");
        }
    }
}