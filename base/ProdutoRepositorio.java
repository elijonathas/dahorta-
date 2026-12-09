import java.util.List;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * A abstracao de persistencia de produtos.
 *
 * Repare que a interface nao fala em SQL, conexao ou MySQL. Ela descreve
 * o QUE pode ser feito com produtos, nao o COMO. E isso que permite ter
 * varias implementacoes (MySQL, memoria) e trocar uma pela outra.
 *
 * Esta interface e o coracao do D do SOLID (DIP): a regra de negocio vai
 * depender dela, e nao de uma classe concreta de banco.
 */
public interface ProdutoRepositorio {

    List<Produto> listarTodos();

    Produto buscarPorId(int id);   // retorna null quando nao existe

    Produto inserir(Produto p);

    boolean atualizar(Produto p);

    boolean remover(int id);
}
