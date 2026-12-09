package com.dahorta.cap37_hexagonal.nucleo;

/**
 * Porta de saida (driven port).
 */
public interface PedidoRepositorio {
    void salvar(Pedido pedido);
}
