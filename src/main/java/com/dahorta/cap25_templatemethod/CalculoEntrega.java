package com.dahorta.cap25_templatemethod;

import java.math.BigDecimal;

public class CalculoEntrega extends CalculoPedido {
    private final BigDecimal taxaFrete;

    public CalculoEntrega(BigDecimal taxaFrete) {
        this.taxaFrete = taxaFrete;
    }

    @Override
    protected BigDecimal calcularFrete(BigDecimal subtotal) {
        return taxaFrete;
    }
}
