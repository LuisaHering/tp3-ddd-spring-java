package com.infnet.TP3_DR4_Luisa.domain;

import com.infnet.TP3_DR4_Luisa.commands.CriarPedidoCommand;
import com.infnet.TP3_DR4_Luisa.events.PedidoCriadoEvent;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Agregado Pedido - Unidade atômica de modificação.
 * Contém CommandHandlers que recebem comandos e aplicam eventos.
 * Anotado com @Aggregate (Axon) e @Entity (JPA).
 */
@Aggregate
@Entity
public class Pedido {

    @AggregateIdentifier
    @Id
    private String id;

    private String clienteId;
    private BigDecimal valorTotal;
    private LocalDateTime dataCriacao;
    private String status;

    // Construtor padrão obrigatório para frameworks
    public Pedido() {
    }

    /**
     * QUESTÃO 6: CommandHandler - Recebe comando e toma decisões de negócio.
     * NÃO altera estado diretamente - apenas aplica eventos.
     */
    @CommandHandler
    public Pedido(CriarPedidoCommand command) {
        // Validações de negócio
        if (command.valorTotal == null || command.valorTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor do pedido deve ser positivo");
        }

        // Aplica evento - Estado será alterado pelo EventSourcingHandler
        AggregateLifecycle.apply(new PedidoCriadoEvent(
                command.id,
                command.clienteId,
                command.valorTotal,
                LocalDateTime.now(),
                StatusPedido.NOVO.name()
        ));
    }

    /**
     * QUESTÃO 7: EventSourcingHandler - Único local que ALTERA o estado do agregado.
     * Invocado:
     * 1. Imediatamente após CommandHandler aplicar evento
     * 2. Durante recarga do agregado (replay de eventos)
     */
    @EventSourcingHandler
    protected void on(PedidoCriadoEvent evento) {
        this.id = evento.id;
        this.clienteId = evento.clienteId;
        this.valorTotal = evento.valorTotal;
        this.dataCriacao = evento.dataCriacao;
        this.status = evento.status;
    }

    // Getters
    public String getId() { return id; }
    public String getClienteId() { return clienteId; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public String getStatus() { return status; }

    // Setters (necessários para JPA)
    public void setId(String id) { this.id = id; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    public void setStatus(String status) { this.status = status; }
}