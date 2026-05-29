package crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MotoristaDB {

    // CREATE
    public boolean adicionar(Motorista m) throws SQLException {
        String sql = "INSERT INTO motorista (nome, email, senha, cnh, veiculo_placa) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getEmail());
            stmt.setString(3, m.getSenha());
            stmt.setString(4, m.getCnh());
            
            if (m.getVeiculo() != null) {
                stmt.setString(5, m.getVeiculo().getPlaca());
            } else {
                stmt.setNull(5, java.sql.Types.VARCHAR);
            }
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        m.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    // READ (Todos)
    public List<Motorista> listarTodos() {
        List<Motorista> lista = new ArrayList<>();
        String sql = "SELECT m.*, v.modelo AS veiculo_modelo " +
                     "FROM motorista m " +
                     "LEFT JOIN veiculo v ON m.veiculo_placa = v.placa";
                     
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Veiculo veiculo = null;
                String placa = rs.getString("veiculo_placa");
                if (placa != null) {
                    veiculo = new Veiculo(placa, rs.getString("veiculo_modelo"));
                }

                Motorista m = new Motorista(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("senha"),
                    rs.getString("cnh"),
                    veiculo 
                );
                
                lista.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // READ (Único)
    public Motorista buscarPorId(int id) {
        String sql = "SELECT m.*, v.modelo AS veiculo_modelo " +
                     "FROM motorista m " +
                     "LEFT JOIN veiculo v ON m.veiculo_placa = v.placa " +
                     "WHERE m.id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Veiculo veiculo = null;
                    String placa = rs.getString("veiculo_placa");
                    if (placa != null) {
                        veiculo = new Veiculo(placa, rs.getString("veiculo_modelo"));
                    }

                    return new Motorista(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha"),
                        rs.getString("cnh"),
                        veiculo
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public boolean atualizar(Motorista m) throws SQLException {
        String sql = "UPDATE motorista SET nome = ?, email = ?, senha = ?, cnh = ?, veiculo_placa = ? WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getEmail());
            stmt.setString(3, m.getSenha());
            stmt.setString(4, m.getCnh());
            
            if (m.getVeiculo() != null) {
                stmt.setString(5, m.getVeiculo().getPlaca());
            } else {
                stmt.setNull(5, java.sql.Types.VARCHAR);
            }
            
            stmt.setInt(6, m.getId());
            
            return stmt.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean remover(int id) {
        String sql = "DELETE FROM motorista WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}