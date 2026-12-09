import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

/*
 * DaHorta : Capitulo 07 (Seguranca)
 * Guarda de senha do jeito certo, usando so o que vem no proprio Java.
 *
 * Tres ideias importantes:
 *  1. Nunca guardamos a senha: guardamos um hash dela.
 *  2. Cada senha tem um salt aleatorio proprio, para que senhas iguais
 *     gerem hashes diferentes e tabelas prontas de ataque nao sirvam.
 *  3. O algoritmo e lento de proposito (muitas iteracoes), o que encarece
 *     a forca bruta.
 *
 * Usamos PBKDF2, que ja vem no Java. Em producao, algoritmos como bcrypt e
 * Argon2 sao ainda mais recomendados, em geral via biblioteca. No seu projeto
 * com Spring Boot, isso vem pronto no Spring Security.
 */
public class SenhaSegura {

    private static final int ITERACOES = 120_000;
    private static final int TAMANHO_SALT = 16;    // bytes
    private static final int TAMANHO_HASH = 256;   // bits
    private static final SecureRandom ALEATORIO = new SecureRandom();

    // Gera um texto seguro para guardar no banco: iteracoes:salt:hash.
    public static String gerarHash(String senha) {
        byte[] salt = new byte[TAMANHO_SALT];
        ALEATORIO.nextBytes(salt);
        byte[] hash = derivar(senha, salt, ITERACOES, TAMANHO_HASH);
        return ITERACOES + ":" + base64(salt) + ":" + base64(hash);
    }

    // Confere uma senha digitada contra o que foi guardado.
    public static boolean verificar(String senha, String armazenado) {
        String[] partes = armazenado.split(":");
        int iteracoes = Integer.parseInt(partes[0]);
        byte[] salt = deBase64(partes[1]);
        byte[] hashEsperado = deBase64(partes[2]);
        byte[] hashTeste = derivar(senha, salt, iteracoes, hashEsperado.length * 8);
        return iguaisEmTempoConstante(hashEsperado, hashTeste);
    }

    private static byte[] derivar(String senha, byte[] salt, int iteracoes, int bits) {
        try {
            PBEKeySpec spec = new PBEKeySpec(senha.toCharArray(), salt, iteracoes, bits);
            SecretKeyFactory fabrica = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return fabrica.generateSecret(spec).getEncoded();
        } catch (Exception e) {
            throw new RuntimeException("falha ao gerar o hash da senha", e);
        }
    }

    // Comparacao em tempo constante: nao revela nada pelo tempo de resposta.
    private static boolean iguaisEmTempoConstante(byte[] a, byte[] b) {
        if (a.length != b.length) {
            return false;
        }
        int diferenca = 0;
        for (int i = 0; i < a.length; i++) {
            diferenca |= a[i] ^ b[i];
        }
        return diferenca == 0;
    }

    private static String base64(byte[] dados) {
        return Base64.getEncoder().encodeToString(dados);
    }

    private static byte[] deBase64(String texto) {
        return Base64.getDecoder().decode(texto);
    }
}
