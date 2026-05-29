package crud;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        
        System.out.println("Iniciando o sistema e conectando ao banco SQLite...");
        try (Connection conn = Conexao.getConexao()) {
            System.out.println("Conexão com o SQLite realizada com sucesso! Arquivo 'sistema.db' pronto.");
        } catch (SQLException e) {
            System.err.println("ERRO CRÍTICO: Não foi possível conectar ao banco de dados!");
            e.printStackTrace();
            System.exit(1); 
        }

        try {
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Menu menu = new Menu();
               
                menu.setLocationRelativeTo(null); 
                menu.setVisible(true);
            }
        });
    }
}