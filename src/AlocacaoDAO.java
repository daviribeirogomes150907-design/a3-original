import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlocacaoDAO {
    private EquipeDAO equipeDAO = new EquipeDAO();
    private ProjetoDAO projetoDAO = new ProjetoDAO();

    public void inserir(Alocacao a) {
        String sql = "INSERT INTO alocacoes (equipe_id, projeto_id) VALUES (?, ?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getEquipe().getId());
            ps.setInt(2, a.getProjeto().getId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) a.setId(rs.getInt(1));
        } catch (SQLException e) {
            System.out.println("Erro ao inserir alocação: " + e.getMessage());
        }
    }

    public List<Alocacao> listarTodos() {
        List<Alocacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM alocacoes";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Equipe eq = equipeDAO.buscarPorId(rs.getInt("equipe_id"));
                Projeto proj = projetoDAO.buscarPorId(rs.getInt("projeto_id"));
                Alocacao al = new Alocacao(eq, proj);
                al.setId(rs.getInt("id"));
                lista.add(al);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar alocações: " + e.getMessage());
        }
        return lista;
    }

    public boolean jaExiste(int equipeId, int projetoId) {
        String sql = "SELECT 1 FROM alocacoes WHERE equipe_id=? AND projeto_id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, equipeId);
            ps.setInt(2, projetoId);
            return ps.executeQuery().next();
        } catch (SQLException e) {
            System.out.println("Erro ao verificar alocação: " + e.getMessage());
        }
        return false;
    }

    public void remover(int id) {
        String sql = "DELETE FROM alocacoes WHERE id = ?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao remover alocação: " + e.getMessage());
        }
    }
}
