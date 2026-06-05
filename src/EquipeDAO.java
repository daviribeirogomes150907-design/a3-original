import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipeDAO {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void inserir(Equipe e) {
        String sql = "INSERT INTO equipes (nome, descricao) VALUES (?, ?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNome());
            ps.setString(2, e.getDescricao());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) e.setId(rs.getInt(1));
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir equipe: " + ex.getMessage());
        }
    }

    public List<Equipe> listarTodos() {
        List<Equipe> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipes";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Equipe eq = mapear(rs);
                eq.getMembros().addAll(buscarMembros(eq.getId(), con));
                lista.add(eq);
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar equipes: " + ex.getMessage());
        }
        return lista;
    }

    public Equipe buscarPorId(int id) {
        String sql = "SELECT * FROM equipes WHERE id = ?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Equipe eq = mapear(rs);
                eq.getMembros().addAll(buscarMembros(id, con));
                return eq;
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao buscar equipe: " + ex.getMessage());
        }
        return null;
    }

    public void atualizar(Equipe e) {
        String sql = "UPDATE equipes SET nome=?, descricao=? WHERE id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNome());
            ps.setString(2, e.getDescricao());
            ps.setInt(3, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar equipe: " + ex.getMessage());
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM equipes WHERE id = ?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erro ao remover equipe: " + ex.getMessage());
        }
    }

    public void adicionarMembro(int equipeId, int usuarioId) {
        String sql = "INSERT IGNORE INTO equipe_membros (equipe_id, usuario_id) VALUES (?, ?)";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, equipeId);
            ps.setInt(2, usuarioId);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erro ao adicionar membro: " + ex.getMessage());
        }
    }

    public void removerMembro(int equipeId, int usuarioId) {
        String sql = "DELETE FROM equipe_membros WHERE equipe_id=? AND usuario_id=?";
        try (Connection con = ConexaoDB.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, equipeId);
            ps.setInt(2, usuarioId);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erro ao remover membro: " + ex.getMessage());
        }
    }

    private List<Usuario> buscarMembros(int equipeId, Connection con) throws SQLException {
        List<Usuario> membros = new ArrayList<>();
        String sql = "SELECT u.* FROM usuarios u JOIN equipe_membros em ON u.id = em.usuario_id WHERE em.equipe_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, equipeId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Usuario u = new Usuario(
                rs.getString("nome_completo"), rs.getString("cpf"),
                rs.getString("email"), rs.getString("cargo"),
                rs.getString("login"), rs.getString("senha"),
                PerfilUsuario.valueOf(rs.getString("perfil"))
            );
            u.setId(rs.getInt("id"));
            membros.add(u);
        }
        return membros;
    }

    private Equipe mapear(ResultSet rs) throws SQLException {
        Equipe e = new Equipe(rs.getString("nome"), rs.getString("descricao"));
        e.setId(rs.getInt("id"));
        return e;
    }
}
