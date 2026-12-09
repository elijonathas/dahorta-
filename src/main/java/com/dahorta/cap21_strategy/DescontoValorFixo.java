package com.dahorta.cap21_strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DescontoValorFixo implements EstrategiaDesconto {
    private final BigDecimal valor;

    public DescontoValorFixo(BigDecimal valor) {
        this.valor = valor;
    }

    @Override
    public BigDecimal calcular(BigDecimal subtotal, BigDecimal frete) {
        return valor.min(subtotal).setScale(2, RoundingMode.HALF_UP);
    }
}
