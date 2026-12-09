package com.dahorta.cap29_memento;

import java.math.BigDecimal;

public class FichaTecnica {
    private final String nome;
    private BigDecimal custo;
    private int rendimento;

    public FichaTecnica(String nome, BigDecimal custoInicial, int rendimentoInicial) {
        this.nome = nome;
        this.custo = custoInicial;
        this.rendimento = rendimentoInicial;
    }

    public void editar(BigDecimal novoCusto, int novoRendimento) {
        this.custo = novoCusto;
        this.rendimento = novoRendimento;
    }

    public Memento salvar() {
        return new MementoFicha(this.custo, this.rendimento);
    }

    public void restaurar(Memento memento) {
        if (memento instanceof MementoFicha mf) {
            this.custo = mf.custo;
            this.rendimento = mf.rendimento;
        }
    }

    @Override
    public String toString() {
        return "FichaTecnica{nome='" + nome + "', custo=" + custo + ", rendimento=" + rendimento + "}";
    }

    // Interface larga acessivel apenas pela FichaTecnica (originador).
    private static final class MementoFicha implements Memento {
        private final BigDecimal custo;
        private final int rendimento;

        private MementoFicha(BigDecimal custo, int rendimento) {
            this.custo = custo;
            this.rendimento = rendimento;
        }
    }
}
