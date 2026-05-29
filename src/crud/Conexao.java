package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    
    private static final String URL = "jdbc:sqlite:sistema.db";

    public static Connection getConexao() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection(URL);
            
            criarTabelasPreDefinidas(conn);
            
            return conn;
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver do SQLite não encontrado!", e);
        }
    }

    private static void criarTabelasPreDefinidas(Connection conn) {
        String sqlVeiculo = "CREATE TABLE IF NOT EXISTS veiculo ("
                          + "placa TEXT PRIMARY KEY, "
                          + "modelo TEXT NOT NULL"
                          + ");";

        String sqlMotorista = "CREATE TABLE IF NOT EXISTS motorista ("
                            + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                            + "nome TEXT NOT NULL, "
                            + "email TEXT UNIQUE NOT NULL, "
                            + "senha TEXT NOT NULL, "
                            + "cnh TEXT NOT NULL, "
                            + "veiculo_placa TEXT UNIQUE, "
                            + "FOREIGN KEY (veiculo_placa) REFERENCES veiculo(placa)"
                            + ");";
        
        String sqlUsuario = "CREATE TABLE IF NOT EXISTS usuario ("
                            + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                            + "nome TEXT NOT NULL, "
                            + "email TEXT UNIQUE NOT NULL, "
                            + "senha TEXT NOT NULL "
                            + ");";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sqlVeiculo);
            stmt.execute(sqlMotorista);
            stmt.execute(sqlUsuario);
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabelas iniciais: " + e.getMessage());
        }
    }
}