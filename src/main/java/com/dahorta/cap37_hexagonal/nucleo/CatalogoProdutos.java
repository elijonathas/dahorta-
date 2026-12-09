package com.dahorta.cap37_hexagonal.nucleo;

import java.util.Optional;

/**
 * Porta de saida (driven port).
 */
public interface CatalogoProdutos {
    Optional<Produto> porId(String id);
}
