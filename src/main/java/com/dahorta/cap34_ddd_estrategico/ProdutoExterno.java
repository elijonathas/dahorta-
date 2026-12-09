package com.dahorta.cap34_ddd_estrategico;

/**
 * Representacao externa (ex.: documento/payload legado ou Firebase) com nomenclatura
 * e unidade (centavos) proprias do sistema externo.
 */
public class ProdutoExterno {
    public final String ref;
    public final String label;
    public final long priceCents;

    public ProdutoExterno(String ref, String label, long priceCents) {
        this.ref = ref;
        this.label = label;
        this.priceCents = priceCents;
    }
}
