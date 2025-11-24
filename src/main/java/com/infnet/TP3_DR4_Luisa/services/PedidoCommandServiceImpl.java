package com.infnet.TP3_DR4_Luisa.services;

import com.infnet.TP3_DR4_Luisa.commands.CriarPedidoCommand;
import com.infnet.TP3_DR4_Luisa.domain.Pedido;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Implementação do serviço de comandos.
 * Utiliza o CommandGateway do Axon para despachar comandos.
 * O CommandGateway é responsável pelo roteamento - baixo acoplamento.
 */
@Service
public class PedidoCommandServiceImpl implements PedidoCommandService {

    private final CommandGateway commandGateway;

    public PedidoCommandServiceImpl(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @Override
    public CompletableFuture<String> criarPedido(Pedido pedido) {
        return commandGateway.send(new CriarPedidoCommand(
                UUID.randomUUID().toString(),
                pedido.getClienteId(),
                pedido.getValorTotal()
        ));
    }
}