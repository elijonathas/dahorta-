package com.dahorta.cap38_persistencia_orm;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Entidade de dominio pura: sem anotacoes de ORM, SQL ou detalhes de conexao.
 */
public class Produto {
    private final String id;
    private final String nome;
    private final BigDecimal preco;

    public Produto(String id, String nome, BigDecimal preco) {
        this.id = Objects.requireNonNull(id);
        this.nome = Objects.requireNonNull(nome);
        this.preco = Objects.requireNonNull(preco);
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }

    @Override
    public String toString() {
        return "Produto{id='" + id + "', nome='" + nome + "', preco=" + preco + "}";
    }
}
