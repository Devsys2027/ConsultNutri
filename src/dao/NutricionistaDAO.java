package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.NutricionistaModel;

public class NutricionistaDAO {
    public void salvar(NutricionistaModel n) throws SQLException {
        String sql = "INSERT INTO nutricionista (nomeNut, cpfNut, telefone1Nut, telefone2Nut, enderecoNut, bairroNut, cepNut, cidadeNut, ufNut, nascNut) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, n.getNomeNut());
            stmt.setString(2, n.getCpfNut());
            stmt.setString(3, n.getTelefone1Nut());
            stmt.setString(4, n.getTelefone2Nut());
            stmt.setString(5, n.getEnderecoNut());
            stmt.setString(6, n.getBairroNut());
            stmt.setString(7, n.getCepNut());
            stmt.setString(8, n.getCidadeNut());
            stmt.setString(9, n.getUfNut());
            stmt.setDate(10, n.getNascNut());
            stmt.executeUpdate();
        }
    }

    public List<NutricionistaModel> listarTodos() {
        List<NutricionistaModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM nutricionista ORDER BY nomeNut";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                NutricionistaModel n = new NutricionistaModel();
                n.setIdNutri(rs.getInt("IDnutri"));
                n.setNomeNut(rs.getString("nomeNut"));
                n.setCpfNut(rs.getString("cpfNut"));
                n.setTelefone1Nut(rs.getString("telefone1Nut"));
                lista.add(n);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
