package com.dahorta.cap31_interpreter;

import java.math.BigDecimal;

public class ProdutoFiltro {
    private final String nome;
    private final boolean vegano;
    private final boolean semGluten;
    private final BigDecimal preco;

    public ProdutoFiltro(String nome, boolean vegano, boolean semGluten, BigDecimal preco) {
        this.nome = nome;
        this.vegano = vegano;
        this.semGluten = semGluten;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public boolean isVegano() {
        return vegano;
    }

    public boolean isSemGluten() {
        return semGluten;
    }

    public BigDecimal getPreco() {
        return preco;
    }
}
