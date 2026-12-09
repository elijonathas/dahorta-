package com.dahorta.cap33_ddd_tatico;

import java.util.Objects;

public class ItemPedido {
    private final String produtoId;
    private final String nomeProduto;
    private final Dinheiro precoUnitario;
    private final int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        Objects.requireNonNull(produto, "Produto e obrigatorio");
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade do item deve ser positiva");
        }
        this.produtoId = produto.getId();
        this.nomeProduto = produto.getNome();
        this.precoUnitario = produto.getPreco();
        this.quantidade = quantidade;
    }

    public String getProdutoId() {
        return produtoId;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public Dinheiro getPrecoUnitario() {
        return precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public Dinheiro subtotal() {
        return precoUnitario.multiplicar(quantidade);
    }

    @Override
    public String toString() {
        return quantidade + "x " + nomeProduto + " (" + subtotal() + ")";
    }
}
