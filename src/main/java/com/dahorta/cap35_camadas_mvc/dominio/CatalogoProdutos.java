package com.dahorta.cap35_camadas_mvc.dominio;

import java.util.Optional;

public interface CatalogoProdutos {
    Optional<Produto> porId(String id);
}
