package com.dahorta.cap25_templatemethod;

import java.math.BigDecimal;

public class CalculoRetirada extends CalculoPedido {
    @Override
    protected BigDecimal calcularFrete(BigDecimal subtotal) {
        return BigDecimal.ZERO;
    }
}
