package com.dahorta.cap30_visitor;

public class VisitanteRelatorio implements VisitanteFicha {
    private final StringBuilder sb = new StringBuilder();

    @Override
    public void visitar(Insumo insumo) {
        sb.append("- Insumo: ").append(insumo.getNome())
          .append(" (qtd=").append(insumo.getQuantidade())
          .append(", unit=").append(insumo.getCustoUnitario()).append(")\n");
    }

    @Override
    public void visitar(Embalagem embalagem) {
        sb.append("- Embalagem: ").append(embalagem.getDescricao())
          .append(" (fixo=").append(embalagem.getCustoFixo()).append(")\n");
    }

    public String getTexto() {
        return sb.toString().trim();
    }
}