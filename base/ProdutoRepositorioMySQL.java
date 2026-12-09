import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * A implementacao de ProdutoRepositorio que fala com o MySQL.
 * E o antigo ProdutoDao do Capitulo 04, agora cumprindo um contrato.
 *
 * Reaproveita Produto.java e Conexao.java do Capitulo 04.
 * Toda SQLException e traduzida em RepositorioException, para nao vazar
 * detalhe de banco para quem usa a abstracao.
 */
public class ProdutoRepositorioMySQL implements ProdutoRepositorio {

    private static final String COLUNAS =
        "id, nome, descricao, preco, disponivel, categoria_id";

    @Override
    public List<Produto> listarTodos() {
        String sql = "SELECT " + COLUNAS + " FROM produto";
        List<Produto> lista = new ArrayList<>();
        try (Connection con = Conexao.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new RepositorioException("falha ao listar produtos", e);
        }
    }

    @Override
    public Produto buscarPorId(int id) {
        String sql = "SELECT " + COLUNAS + " FROM produto WHERE id = ?";
        try (Connection con = Conexao.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RepositorioException("falha ao buscar produto", e);
        }
    }

    @Override
    public Produto inserir(Produto p) {
        String sql = "INSERT INTO produto (nome, descricao, preco, disponivel, categoria_id) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexao.abrir();
             PreparedStatement ps =
                 con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(ps, p);
            ps.executeUpdate();
            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    p.setId(chaves.getInt(1));
                }
            }
            return p;
        } catch (SQLException e) {
            throw new RepositorioException("falha ao inserir produto", e);
        }
    }

    @Override
    public boolean atualizar(Produto p) {
        String sql = "UPDATE produto SET nome = ?, descricao = ?, preco = ?, "
                   + "disponivel = ?, categoria_id = ? WHERE id = ?";
        try (Connection con = Conexao.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            preencher(ps, p);
            ps.setInt(6, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RepositorioException("falha ao atualizar produto", e);
        }
    }

    @Override
    public boolean remover(int id) {
        String sql = "DELETE FROM produto WHERE id = ?";
        try (Connection con = Conexao.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RepositorioException("falha ao remover produto", e);
        }
    }

    private void preencher(PreparedStatement ps, Produto p) throws SQLException {
        ps.setString(1, p.getNome());
        ps.setString(2, p.getDescricao());
        ps.setBigDecimal(3, p.getPreco());
        ps.setBoolean(4, p.isDisponivel());
        ps.setInt(5, p.getCategoriaId());
    }

    private Produto mapear(ResultSet rs) throws SQLException {
        Produto p = new Produto();
        p.setId(rs.getInt("id"));
        p.setNome(rs.getString("nome"));
        p.setDescricao(rs.getString("descricao"));
        p.setPreco(rs.getBigDecimal("preco"));
        p.setDisponivel(rs.getBoolean("disponivel"));
        p.setCategoriaId(rs.getInt("categoria_id"));
        return p;
    }
}
