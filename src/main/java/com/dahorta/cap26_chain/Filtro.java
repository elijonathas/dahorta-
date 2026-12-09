package com.dahorta.cap26_chain;

public abstract class Filtro {
    private Filtro proximo;

    public Filtro encadear(Filtro proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public boolean processar(Requisicao req) {
        if (!verificar(req)) {
            return false;
        }
        if (proximo != null) {
            return proximo.processar(req);
        }
        return true;
    }

    protected abstract boolean verificar(Requisicao req);
}
