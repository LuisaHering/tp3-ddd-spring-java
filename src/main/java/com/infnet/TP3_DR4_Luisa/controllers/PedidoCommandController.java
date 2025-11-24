package com.infnet.TP3_DR4_Luisa.controllers;

import com.infnet.TP3_DR4_Luisa.domain.Pedido;
import com.infnet.TP3_DR4_Luisa.services.PedidoCommandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping(value = "/pedidos")
@Tag(name = "Pedidos - Comandos", description = "Operações de escrita (Commands)")
public class PedidoCommandController {

    private final PedidoCommandService service;

    public PedidoCommandController(PedidoCommandService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Criar novo pedido")
    public CompletableFuture<String> criarPedido(@RequestBody Pedido pedido) {
        return service.criarPedido(pedido);
    }
}