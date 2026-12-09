package com.dahorta.cap33_ddd_tatico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Raiz de Agregado: unica porta de entrada para alterar itens e confirmar o pedido,
 * protegendo os invariantes do conjunto.
 */
public class Pedido {
    private final String id;
    private final List<ItemPedido> itens = new ArrayList<>();
    private boolean confirmado;

    public Pedido(String id) {
        this.id = Objects.requireNonNull(id, "id do pedido e obrigatorio");
    }

    public String getId() {
        return id;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public List<ItemPedido> itens() {
        return Collections.unmodifiableList(itens);
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (confirmado) {
            throw new IllegalStateException("Nao e permitido alterar itens apos confirmar o pedido");
        }
        itens.add(new ItemPedido(produto, quantidade));
    }

    public void confirmar() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("Nao e possivel confirmar um pedido sem itens");
        }
        this.confirmado = true;
    }

    public Dinheiro total() {
        Dinheiro soma = Dinheiro.ZERO;
        for (ItemPedido item : itens) {
            soma = soma.somar(item.subtotal());
        }
        return soma;
    }

    @Override
    public String toString() {
        return "Pedido{id='" + id + "', confirmado=" + confirmado + ", total=" + total() + ", itens=" + itens + "}";
    }
}
