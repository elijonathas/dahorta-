package com.dahorta.cap37_hexagonal.nucleo;

import java.util.List;
import java.util.Objects;

public class CriarPedidoService implements CriarPedidoUseCase {
    private final CatalogoProdutos catalogo;
    private final PedidoRepositorio repositorio;
    private final NotificadorPedido notificador;

    public CriarPedidoService(CatalogoProdutos catalogo, PedidoRepositorio repositorio, NotificadorPedido notificador) {
        this.catalogo = Objects.requireNonNull(catalogo);
        this.repositorio = Objects.requireNonNull(repositorio);
        this.notificador = Objects.requireNonNull(notificador);
    }

    @Override
    public Resumo criar(String pedidoId, List<ItemComando> itens) {
        Pedido pedido = new Pedido(pedidoId);
        for (ItemComando item : itens) {
            Produto produto = catalogo.porId(item.produtoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado: " + item.produtoId()));
            pedido.adicionar(produto, item.quantidade());
        }
        repositorio.salvar(pedido);
        notificador.pedidoCriado(pedido.getId(), pedido.total());
        return new Resumo(pedido.getId(), pedido.total());
    }
}
