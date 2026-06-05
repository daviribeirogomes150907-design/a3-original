import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjetoDAO {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void inserir(Projeto p) {
        String sql = "INSERT INTO projetos (nome, descricao, data_inicio, data_termino_prevista, status, gerente_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNome());
            ps.setString(2, p.getDescricao());
            ps.setString(3, p.getDataInicio());
            ps.setString(4, p.getDataTerminoPrevista());
            ps.setString(5, p.getStatus().name());
            ps.setInt(6, p.getGerente().getId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) p.setId(rs.getInt(1));
        } catch (SQLException e) {
            System.out.println("Erro ao inserir projeto: " + e.getMessage());
        }
    }

    public List<Projeto> listarTodos() {
        List<Projeto> lista = new ArrayList<>();
        String sql = "SELECT * FROM projetos";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.out.println("Erro ao listar projetos: " + e.getMessage());
        }
        return lista;
    }

    public Projeto buscarPorId(int id) {
        String sql = "SELECT * FROM projetos WHERE id = ?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar projeto: " + e.getMessage());
        }
        return null;
    }

    public void atualizar(Projeto p) {
        String sql = "UPDATE projetos SET nome=?, descricao=?, data_termino_prevista=?, status=?, gerente_id=? WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNome());
            ps.setString(2, p.getDescricao());
            ps.setString(3, p.getDataTerminoPrevista());
            ps.setString(4, p.getStatus().name());
            ps.setInt(5, p.getGerente().getId());
            ps.setInt(6, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar projeto: " + e.getMessage());
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM projetos WHERE id = ?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao remover projeto: " + e.getMessage());
        }
    }

    private Projeto mapear(ResultSet rs) throws SQLException {
        Usuario gerente = usuarioDAO.buscarPorId(rs.getInt("gerente_id"));
        Projeto p = new Projeto(
            rs.getString("nome"),
            rs.getString("descricao"),
            rs.getString("data_inicio"),
            rs.getString("data_termino_prevista"),
            StatusProjeto.valueOf(rs.getString("status")),
            gerente
        );
        p.setId(rs.getInt("id"));
        return p;
    }
}
