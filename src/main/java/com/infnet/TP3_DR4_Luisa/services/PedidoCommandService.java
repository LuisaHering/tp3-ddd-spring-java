package com.infnet.TP3_DR4_Luisa.services;

import com.infnet.TP3_DR4_Luisa.domain.Pedido;
import java.util.concurrent.CompletableFuture;

/**
 * Interface do serviço de comandos.
 * Define operações que modificam o estado do agregado Pedido.
 */
public interface PedidoCommandService {
    CompletableFuture<String> criarPedido(Pedido pedido);
}