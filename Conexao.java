import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * DaHorta : Capitulo 07 (Seguranca)
 * A conexao com o banco, agora sem segredo no codigo.
 *
 * No Capitulo 04 a senha estava escrita aqui. Isso era inseguro: segredo no
 * codigo acaba no controle de versao, e segredo no Git e quase impossivel de
 * apagar de verdade. A correcao e ler os segredos de variaveis de ambiente,
 * que ficam fora do codigo e fora do repositorio.
 */
public class Conexao {

    private static final String URL =
        ambiente("DAHORTA_DB_URL", "jdbc:mysql://localhost:3306/dahorta");
    private static final String USUARIO = ambiente("DAHORTA_DB_USER", null);
    private static final String SENHA = ambiente("DAHORTA_DB_PASS", null);

    public static Connection abrir() throws SQLException {
        if (USUARIO == null || SENHA == null) {
            throw new IllegalStateException(
                "Defina as variaveis de ambiente DAHORTA_DB_USER e DAHORTA_DB_PASS antes de iniciar o servidor.");
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    private static String ambiente(String chave, String padrao) {
        String valor = System.getenv(chave);
        return (valor != null && !valor.isBlank()) ? valor : padrao;
    }
}
