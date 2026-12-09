/*
 * DaHorta : Capitulo 07 (Seguranca)
 * Demonstra o hash de senha em acao.
 *
 *   javac SenhaSegura.java DemoSenha.java
 *   java DemoSenha
 *
 * Rode duas vezes: o texto guardado muda a cada vez, porque o salt e
 * aleatorio. Ainda assim, a verificacao continua funcionando.
 */
public class DemoSenha {

    public static void main(String[] args) {
        String senhaReal = "bowlVerde#2026";

        String guardado = SenhaSegura.gerarHash(senhaReal);
        System.out.println("Guardado no banco: " + guardado);

        System.out.println("Login correto: " + SenhaSegura.verificar("bowlVerde#2026", guardado));
        System.out.println("Login errado:  " + SenhaSegura.verificar("senhaQualquer", guardado));
    }
}
