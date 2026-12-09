package com.dahorta.cap26_chain;

public class DemoChain {
    public static void main(String[] args) {
        Filtro cors = new FiltroCors();
        cors.encadear(new FiltroAutenticacao())
            .encadear(new FiltroValidacao());

        Requisicao valida = new Requisicao("http://localhost:5500", "Bearer token123", "{\"nome\":\"Bowl\"}");
        System.out.println("Requisicao valida aceita? " + cors.processar(valida));

        Requisicao semAuth = new Requisicao("http://localhost:5500", "", "{\"nome\":\"Bowl\"}");
        System.out.println("Requisicao sem auth aceita? " + cors.processar(semAuth));
    }
}
