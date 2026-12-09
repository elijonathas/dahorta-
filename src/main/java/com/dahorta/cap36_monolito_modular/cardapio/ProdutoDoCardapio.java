package com.dahorta.cap36_monolito_modular.cardapio;

import java.math.BigDecimal;

/**
 * Contrato publico exposto pelo modulo de Cardapio: nao expoe custo interno.
 */
public record ProdutoDoCardapio(String id, String nome, BigDecimal precoVenda) {}
