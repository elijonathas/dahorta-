package com.dahorta.cap26_chain;

public class FiltroCors extends Filtro {
    @Override
    protected boolean verificar(Requisicao req) {
        boolean ok = req.getOrigem() != null && !req.getOrigem().isBlank();
        System.out.println("[FiltroCORS] " + (ok ? "aprovado" : "bloqueado"));
        return ok;
    }
}
