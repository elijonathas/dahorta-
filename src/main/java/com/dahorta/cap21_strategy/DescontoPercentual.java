package com.dahorta.cap21_strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DescontoPercentual implements EstrategiaDesconto {
    private final BigDecimal percentual;

    public DescontoPercentual(BigDecimal percentual) {
        this.percentual = percentual;
    }

    @Override
    public BigDecimal calcular(BigDecimal subtotal, BigDecimal frete) {
        return subtotal.multiply(percentual).setScale(2, RoundingMode.HALF_UP);
    }
}
