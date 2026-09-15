/*
 * DaHorta : Capitulo 01
 * Objetivo: confirmar que o Java esta instalado e rodando.
 * Nada de framework, nada de servidor ainda. So o "ola, mundo" da cozinha.
 *
 * Como rodar (no terminal, dentro desta pasta):
 *   javac OlaDaHorta.java
 *   java OlaDaHorta
 *
 * Se aparecer a mensagem na tela, seu ambiente Java esta pronto.
 */
public class OlaDaHorta {

    public static void main(String[] args) {
        System.out.println("DaHorta no ar: ambiente Java pronto.");
        System.out.println("Versao do Java em uso: " + System.getProperty("java.version"));

        // Um lembrete do que vamos construir: o ciclo de vida do pedido.
        String[] estados = { "received", "preparing", "ready", "delivering", "delivered" };
        System.out.print("Ciclo de vida do pedido: ");
        for (int i = 0; i < estados.length; i++) {
            System.out.print(estados[i]);
            if (i < estados.length - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}
