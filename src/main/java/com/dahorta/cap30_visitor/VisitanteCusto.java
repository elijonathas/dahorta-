package com.dahorta.cap30_visitor;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class VisitanteCusto implements VisitanteFicha {
    private BigDecimal total = BigDecimal.ZERO;

    @Override
    public void visitar(Insumo insumo) {
        BigDecimal subtotal = insumo.getQuantidade().multiply(insumo.getCustoUnitario());
        total = total.add(subtotal);
    }

    @Override
    public void visitar(Embalagem embalagem) {
        total = total.add(embalagem.getCustoFixo());
    }

    public BigDecimal getTotal() {
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
