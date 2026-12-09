package com.dahorta.cap35_camadas_mvc.aplicacao;

import java.util.List;

public record CriarPedidoComando(String pedidoId, List<ItemSolicitado> itens) {
    public record ItemSolicitado(String produtoId, int quantidade) {}
}
