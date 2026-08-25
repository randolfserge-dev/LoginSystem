import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/loginsystem";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
    }

    public boolean userRegister(String email, String user, String password) {
        String sql = "INSERT INTO usuarios(email, usuario, senha) VALUES(?, ?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, user);
            stmt.setString(3, password);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("ERRO: Email ou usuario ja cadastrado no sistema.");
        } else {
                System.out.println("Erro ao salvar no banco "+e.getMessage());
            }
            return false;
        }
    }

    public String autenticarUsuario(String emailOrUser, String senha) {
        String sql = "SELECT * FROM usuarios WHERE(email = ? OR usuario = ?) AND senha = ?";

    try (Connection conn = conectar();
    PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, emailOrUser);
        stmt.setString(2, emailOrUser);
        stmt.setString(3, senha);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getString("usuario");
        }
    }catch (SQLException e) {
        System.out.println("Erro ao validar login: "+e.getMessage());
    }
       return null;
    }
}

