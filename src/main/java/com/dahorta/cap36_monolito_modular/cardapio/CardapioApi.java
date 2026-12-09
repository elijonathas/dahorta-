package com.dahorta.cap36_monolito_modular.cardapio;

import java.util.Optional;

public interface CardapioApi {
    Optional<ProdutoDoCardapio> buscarProdutoPorId(String id);
}
