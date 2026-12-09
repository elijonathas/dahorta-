package com.dahorta.cap30_visitor;

import java.util.ArrayList;
import java.util.List;

public class FichaTecnica {
    private final List<ElementoFicha> elementos = new ArrayList<>();

    public void adicionar(ElementoFicha elemento) {
        elementos.add(elemento);
    }

    public void percorrer(VisitanteFicha visitante) {
        for (ElementoFicha elemento : elementos) {
            elemento.aceitar(visitante);
        }
    }
}
