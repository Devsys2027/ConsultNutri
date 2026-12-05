package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexaoDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/consultnutri?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "mybank75"; // Insira sua senha do MySQL

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro de conexão com o banco: " + e.getMessage());
            
            return null;
        }
    }
}
