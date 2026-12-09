package com.dahorta.cap20_flyweight;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Fabrica de flyweights: garante que cada insumo exista uma unica vez em cache.
public class FabricaInsumos {
    private final Map<String, Insumo> cache = new HashMap<>();

    public Insumo obter(String nome, String unidade, List<String> alergenos) {
        String chave = nome.trim().toLowerCase() + "|" + unidade.trim().toLowerCase();
        return cache.computeIfAbsent(chave, k -> new Insumo(nome, unidade, alergenos));
    }

    public int totalInsumosDistintos() {
        return cache.size();
    }
}
