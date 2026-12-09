/*
 * DaHorta : Capitulo 06 (SOLID)
 * Erro de persistencia, em termos do dominio, sem expor SQL.
 *
 * Se a interface ProdutoRepositorio lancasse SQLException, ela vazaria um
 * detalhe de infraestrutura (que por baixo ha um banco SQL). Para manter a
 * abstracao limpa, a implementacao de banco traduz a SQLException nesta
 * excecao de dominio.
 */
public class RepositorioException extends RuntimeException {

    public RepositorioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
