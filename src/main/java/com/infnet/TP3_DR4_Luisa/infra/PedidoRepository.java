package com.infnet.TP3_DR4_Luisa.infra;

import com.infnet.TP3_DR4_Luisa.domain.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository JPA para persistência do Read Model (estado atual).
 * Separado do Event Store - princípio do CQRS.
 */
public interface PedidoRepository extends JpaRepository<Pedido, String> {
}