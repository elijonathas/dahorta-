package com.dahorta.cap33_ddd_tatico;

import java.util.Objects;

/**
 * Entidade definida pela sua identidade imutavel (id).
 */
public class Produto {
    private final String id;
    private String nome;
    private Dinheiro preco;

    public Produto(String id, String nome, Dinheiro preco) {
        this.id = Objects.requireNonNull(id, "id e obrigatorio");
        renomear(nome);
        alterarPreco(preco);
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Dinheiro getPreco() {
        return preco;
    }

    public void renomear(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto e obrigatorio");
        }
        this.nome = novoNome.trim();
    }

    public void alterarPreco(Dinheiro novoPreco) {
        this.preco = Objects.requireNonNull(novoPreco, "Preco e obrigatorio");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Produto produto)) return false;
        return id.equals(produto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Produto{id='" + id + "', nome='" + nome + "', preco=" + preco + "}";
    }
}
