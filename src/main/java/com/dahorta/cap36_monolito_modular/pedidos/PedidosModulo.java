package com.dahorta.cap36_monolito_modular.pedidos;

import com.dahorta.cap36_monolito_modular.cardapio.CardapioApi;
import com.dahorta.cap36_monolito_modular.cardapio.ProdutoDoCardapio;
import java.math.BigDecimal;

public class PedidosModulo {
    private final CardapioApi cardapioApi;

    public PedidosModulo(CardapioApi cardapioApi) {
        this.cardapioApi = cardapioApi;
    }

    public BigDecimal calcularSubtotalItem(String produtoId, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        ProdutoDoCardapio produto = cardapioApi.buscarProdutoPorId(produtoId)
                .orElseThrow(() -> new IllegalArgumentException("Produto inexistente: " + produtoId));
        return produto.precoVenda().multiply(BigDecimal.valueOf(quantidade));
    }
}
