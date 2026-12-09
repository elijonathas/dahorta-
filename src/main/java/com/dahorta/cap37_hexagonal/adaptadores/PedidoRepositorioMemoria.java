package com.dahorta.cap37_hexagonal.adaptadores;

import com.dahorta.cap37_hexagonal.nucleo.Pedido;
import com.dahorta.cap37_hexagonal.nucleo.PedidoRepositorio;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PedidoRepositorioMemoria implements PedidoRepositorio {
    private final Map<String, Pedido> pedidos = new ConcurrentHashMap<>();

    @Override
    public void salvar(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
    }
}
