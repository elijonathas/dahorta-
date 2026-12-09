package com.dahorta.cap37_hexagonal.nucleo;

import java.math.BigDecimal;
import java.util.List;

/**
 * Porta de entrada (driving port): expoe o caso de uso ao mundo externo.
 */
public interface CriarPedidoUseCase {
    record ItemComando(String produtoId, int quantidade) {}
    record Resumo(String pedidoId, BigDecimal total) {}

    Resumo criar(String pedidoId, List<ItemComando> itens);
}
