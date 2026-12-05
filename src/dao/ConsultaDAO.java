package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.CadConsulta;

public class ConsultaDAO {
    public void agendar(CadConsulta c) throws SQLException {
        String sql = "INSERT INTO consulta (id_paciente, id_nutricionista, data_consulta, hora_consulta, status, observacoes) VALUES (?, ?, ?, ?, 'Agendada', ?)";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, c.getIdPaciente());
            stmt.setInt(2, c.getIdNutricionista());
            stmt.setDate(3, c.getDataConsulta());
            stmt.setTime(4, c.getHoraConsulta());
            stmt.setString(5, c.getObservacoes());
            stmt.executeUpdate();
        }
    }

    public List<CadConsulta> listarConsultas() {
        List<CadConsulta> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.id_paciente, c.id_nutricionista, p.nome AS paciente, n.nomeNut AS nutricionista, " +
                     "c.data_consulta, c.hora_consulta, c.status, c.observacoes " +
                     "FROM consulta c " +
                     "INNER JOIN paciente p ON c.id_paciente = p.id " +
                     "INNER JOIN nutricionista n ON c.id_nutricionista = n.IDnutri " +
                     "ORDER BY c.data_consulta, c.hora_consulta";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                CadConsulta c = new CadConsulta();
                c.setId(rs.getInt("id"));
                c.setIdPaciente(rs.getInt("id_paciente"));
                c.setIdNutricionista(rs.getInt("id_nutricionista"));
                c.setNomePaciente(rs.getString("paciente"));
                c.setNomeNutricionista(rs.getString("nutricionista"));
                c.setDataConsulta(rs.getDate("data_consulta"));
                c.setHoraConsulta(rs.getTime("hora_consulta"));
                c.setStatus(rs.getString("status"));
                c.setObservacoes(rs.getString("observacoes"));
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void atualizarDetalhes(int idConsulta, String status, String observacoes) throws SQLException {
        String sql = "UPDATE consulta SET status = ?, observacoes = ? WHERE id = ?";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setString(2, observacoes);
            stmt.setInt(3, idConsulta);
            stmt.executeUpdate();
        }
    }

    public void excluir(int idConsulta) throws SQLException {
        String sql = "DELETE FROM consulta WHERE id = ?";
        try (Connection conn = ConexaoDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idConsulta);
            stmt.executeUpdate();
        }
    }
}
