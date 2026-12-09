package com.dahorta.cap29_memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistoricoFichas {
    private final Deque<Memento> pilha = new ArrayDeque<>();

    public void salvar(Memento memento) {
        if (memento != null) {
            pilha.push(memento);
        }
    }

    public Memento desfazer() {
        return pilha.isEmpty() ? null : pilha.pop();
    }
}
