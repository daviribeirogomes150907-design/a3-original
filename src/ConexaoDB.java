import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static final String URL    = "jdbc:mysql://localhost:3306/gestao_projetos";
    private static final String USUARIO = "root";     // troque pelo seu usuário
    private static final String SENHA = "150907";   // troque pela sua senha

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
