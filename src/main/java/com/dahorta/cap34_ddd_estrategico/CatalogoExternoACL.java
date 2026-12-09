package com.dahorta.cap34_ddd_estrategico;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Camada Anticorrupcao (Anti-Corruption Layer / Adapter): traduz ProdutoExterno
 * (ref, label, priceCents) para o modelo limpo Produto (id, nome, preco em reais).
 */
public class CatalogoExternoACL implements CatalogoProdutos {
    private final List<ProdutoExterno> fonteExterna;

    public CatalogoExternoACL(List<ProdutoExterno> fonteExterna) {
        this.fonteExterna = Objects.requireNonNull(fonteExterna);
    }

    private Produto traduzir(ProdutoExterno externo) {
        BigDecimal precoReais = BigDecimal.valueOf(externo.priceCents)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return new Produto(externo.ref, externo.label, precoReais);
    }

    @Override
    public Optional<Produto> buscarPorId(String id) {
        return fonteExterna.stream()
                .filter(item -> item.ref.equals(id))
                .findFirst()
                .map(this::traduzir);
    }

    @Override
    public List<Produto> listarTodos() {
        return fonteExterna.stream()
                .map(this::traduzir)
                .toList();
    }
}
