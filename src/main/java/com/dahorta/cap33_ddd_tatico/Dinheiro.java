package com.dahorta.cap33_ddd_tatico;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Objeto de Valor imutavel com igualdade baseada no conteudo monetario.
 */
public final class Dinheiro {
    public static final Dinheiro ZERO = new Dinheiro(BigDecimal.ZERO);
    private final BigDecimal valor;

    private Dinheiro(BigDecimal valor) {
        Objects.requireNonNull(valor, "Valor monetario nao pode ser nulo");
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor monetario nao pode ser negativo");
        }
        this.valor = valor.setScale(2, RoundingMode.HALF_UP);
    }

    public static Dinheiro de(String valor) {
        return new Dinheiro(new BigDecimal(valor));
    }

    public static Dinheiro de(BigDecimal valor) {
        return new Dinheiro(valor);
    }

    public BigDecimal comoBigDecimal() {
        return valor;
    }

    public Dinheiro somar(Dinheiro outro) {
        Objects.requireNonNull(outro, "Outro Dinheiro nao pode ser nulo");
        return new Dinheiro(this.valor.add(outro.valor));
    }

    public Dinheiro multiplicar(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade nao pode ser negativa");
        }
        return new Dinheiro(this.valor.multiply(BigDecimal.valueOf(quantidade)));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dinheiro dinheiro)) return false;
        return valor.compareTo(dinheiro.valor) == 0;
    }

    @Override
    public int hashCode() {
        return valor.stripTrailingZeros().hashCode();
    }

    @Override
    public String toString() {
        return "R$ " + valor.toPlainString();
    }
}
