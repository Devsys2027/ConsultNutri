package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Paciente;

public class PacienteDAO {
    public void salvar(Paciente p) throws SQLException {
        String sql = "INSERT INTO paciente (nome, cpf, telefone1, telefone2, endereco, bairro, cep, cidade, uf, data_nascimento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setString(3, p.getTelefone1());
            stmt.setString(4, p.getTelefone2());
            stmt.setString(5, p.getEndereco());
            stmt.setString(6, p.getBairro());
            stmt.setString(7, p.getCep());
            stmt.setString(8, p.getCidade());
            stmt.setString(9, p.getUf());
            stmt.setDate(10, p.getDataNascimento());
            stmt.executeUpdate();
        }
    }

    public List<Paciente> listarTodos() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM paciente ORDER BY nome";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Paciente p = new Paciente();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setCpf(rs.getString("cpf"));
                p.setTelefone1(rs.getString("telefone1"));
                p.setCidade(rs.getString("cidade"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
