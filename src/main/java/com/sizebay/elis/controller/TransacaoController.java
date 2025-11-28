package com.sizebay.elis.controller;

import com.sizebay.elis.dto.TransacaoRequest;
import com.sizebay.elis.model.Cliente;
import com.sizebay.elis.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/clientes")
public class TransacaoController {

    private final ClienteService clienteService;

    public TransacaoController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping("/{id}/transacoes")
    public ResponseEntity<?> criarTransacao(
            @PathVariable int id,
            @RequestBody TransacaoRequest req
    ) {

        try {
            // -------- VALIDAR VALOR --------
            int valor = req.getValor();
            if (valor <= 0) {
                return ResponseEntity.unprocessableEntity().body("Valor inválido");
            }

            // -------- VALIDAR TIPO --------
            String tipo = req.getTipo();
            if (tipo == null || !(tipo.equals("c") || tipo.equals("d"))) {
                return ResponseEntity.unprocessableEntity().body("Tipo inválido");
            }

            // -------- VALIDAR DESCRIÇÃO --------
            String descricao = req.getDescricao();
            if (descricao == null || descricao.length() < 1 || descricao.length() > 10) {
                return ResponseEntity.unprocessableEntity().body("Descrição inválida");
            }

            // -------- EXECUTAR TRANSACAO --------
            Cliente cliente = clienteService.registrarTransacao(id, valor, tipo, descricao);

            // -------- RESPOSTA SUCESSO (200 OK) --------
            return ResponseEntity.ok(
                    Map.of(
                            "limite", cliente.getLimite(),
                            "saldo", cliente.getSaldo()
                    )
            );

        } catch (IllegalStateException e) {
            // saldo não pode ultrapassar o limite
            return ResponseEntity.unprocessableEntity().body("Saldo insuficiente");

        } catch (NoSuchElementException e) {
            // ID inexistente
            return ResponseEntity.status(404).body("Cliente não encontrado");
        }
    }
}
