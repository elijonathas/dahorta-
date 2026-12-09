package com.dahorta.cap36_monolito_modular.cardapio;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CardapioModulo implements CardapioApi {
    private final Map<String, ProdutoInterno> itens = new ConcurrentHashMap<>();

    public void cadastrarItem(String id, String nome, java.math.BigDecimal precoVenda, java.math.BigDecimal custoProducao) {
        itens.put(id, new ProdutoInterno(id, nome, precoVenda, custoProducao));
    }

    @Override
    public Optional<ProdutoDoCardapio> buscarProdutoPorId(String id) {
        return Optional.ofNullable(itens.get(id)).map(ProdutoInterno::paraContratoPublico);
    }
}
