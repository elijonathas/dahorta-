package com.dahorta.cap36_monolito_modular.cardapio;

import java.math.BigDecimal;

/**
 * Classe interna do modulo de Cardapio (package-private): contem custo/CMV
 * que nao deve vazar para outros modulos.
 */
class ProdutoInterno {
    final String id;
    final String nome;
    final BigDecimal precoVenda;
    final BigDecimal custoProducao;

    ProdutoInterno(String id, String nome, BigDecimal precoVenda, BigDecimal custoProducao) {
        this.id = id;
        this.nome = nome;
        this.precoVenda = precoVenda;
        this.custoProducao = custoProducao;
    }

    ProdutoDoCardapio paraContratoPublico() {
        return new ProdutoDoCardapio(id, nome, precoVenda);
    }
}
