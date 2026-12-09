package com.dahorta.cap33_ddd_tatico;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class PedidoRepositorioMemoria implements PedidoRepositorio {
    private final Map<String, Pedido> armazenamento = new ConcurrentHashMap<>();

    @Override
    public void salvar(Pedido pedido) {
        armazenamento.put(pedido.getId(), pedido);
    }

    @Override
    public Optional<Pedido> porId(String id) {
        return Optional.ofNullable(armazenamento.get(id));
    }
}
