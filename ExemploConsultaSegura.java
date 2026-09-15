import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * DaHorta : Capitulo 07 (Seguranca)
 * O contraste entre concatenar (inseguro) e parametrizar (seguro).
 *
 * O metodo inseguro existe APENAS para mostrar o problema. Nunca use algo
 * parecido em codigo de verdade. Ele nem executa nada: so devolve o texto da
 * consulta para voce ver como a entrada se mistura ao comando.
 */
public class ExemploConsultaSegura {

    // NUNCA use. Mostra como a entrada vira parte do comando SQL.
    public static String consultaInsegura(String nomeDigitado) {
        // Se nomeDigitado for   ' OR '1'='1   a condicao fica sempre verdadeira
        // e a consulta passa a devolver todas as linhas da tabela.
        return "SELECT * FROM produto WHERE nome = '" + nomeDigitado + "'";
    }

    // Forma correta: a entrada vai como parametro, tratada como dado, nunca como codigo.
    public static List<String> buscaSegura(Connection con, String nomeDigitado) throws SQLException {
        String sql = "SELECT nome FROM produto WHERE nome = ?";
        List<String> nomes = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nomeDigitado);   // o valor jamais e interpretado como SQL
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    nomes.add(rs.getString("nome"));
                }
            }
        }
        return nomes;
    }
}
