package com.dahorta.cap21_strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DescontoFreteGratis implements EstrategiaDesconto {
    @Override
    public BigDecimal calcular(BigDecimal subtotal, BigDecimal frete) {
        return frete.setScale(2, RoundingMode.HALF_UP);
    }
}
