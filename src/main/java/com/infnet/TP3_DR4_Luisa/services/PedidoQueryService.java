package com.infnet.TP3_DR4_Luisa.services;

import com.infnet.TP3_DR4_Luisa.domain.Pedido;
import java.util.List;
import java.util.Optional;

public interface PedidoQueryService {
    List<Object> listarEventos(String id);
    Optional<Pedido> obterPorId(String id);
}