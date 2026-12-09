package com.dahorta.cap35_camadas_mvc.infraestrutura;

import com.dahorta.cap35_camadas_mvc.dominio.Pedido;
import com.dahorta.cap35_camadas_mvc.dominio.PedidoRepositorio;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PedidoRepositorioMemoria implements PedidoRepositorio {
    private final Map<String, Pedido> pedidos = new ConcurrentHashMap<>();

    @Override
    public void salvar(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
    }
}
