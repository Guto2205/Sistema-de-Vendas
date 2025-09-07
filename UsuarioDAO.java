package ProjetoElétrica.src.com.dao;

import java.sql.*;

public class UsuarioDAO {

    private final String URL = "jdbc:mysql://localhost:3306/ProjetoEletrica";
    private final String USER = "root";
    private final String PASS = "";

    public boolean autenticar(String usuario, String senha) {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND senha = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, senha);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
