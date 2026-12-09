package com.dahorta.cap33_ddd_tatico;

import java.util.Optional;

public interface PedidoRepositorio {
    void salvar(Pedido pedido);
    Optional<Pedido> porId(String id);
}
