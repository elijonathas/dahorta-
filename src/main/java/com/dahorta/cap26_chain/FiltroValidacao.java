package com.dahorta.cap26_chain;

public class FiltroValidacao extends Filtro {
    @Override
    protected boolean verificar(Requisicao req) {
        boolean ok = req.getCorpo() != null && !req.getCorpo().isBlank();
        System.out.println("[FiltroValidacao] " + (ok ? "corpo valido" : "corpo invalido"));
        return ok;
    }
}
