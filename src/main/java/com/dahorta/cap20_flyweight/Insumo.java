package com.dahorta.cap20_flyweight;

import java.util.Collections;
import java.util.List;

// Objeto compartilhado (Flyweight): guarda estado intrinseco imutavel.
public final class Insumo {
    private final String nome;
    private final String unidade;
    private final List<String> alergenos;

    public Insumo(String nome, String unidade, List<String> alergenos) {
        this.nome = nome;
        this.unidade = unidade;
        this.alergenos = alergenos == null
                ? Collections.emptyList()
                : Collections.unmodifiableList(List.copyOf(alergenos));
    }

    public String getNome() {
        return nome;
    }

    public String getUnidade() {
        return unidade;
    }

    public List<String> getAlergenos() {
        return alergenos;
    }
}
