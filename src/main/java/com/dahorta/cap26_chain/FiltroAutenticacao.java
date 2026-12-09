package com.dahorta.cap26_chain;

public class FiltroAutenticacao extends Filtro {
    @Override
    protected boolean verificar(Requisicao req) {
        boolean ok = req.getTokenAuth() != null && req.getTokenAuth().startsWith("Bearer ");
        System.out.println("[FiltroAuth] " + (ok ? "autenticado" : "nao autorizado"));
        return ok;
    }
}
