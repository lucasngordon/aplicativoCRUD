package crud;

public class TelaMotorista extends javax.swing.JDialog {

    private MotoristaDB motoristaDb = new MotoristaDB();
    
    public TelaMotorista(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        atualizarTabela();
    }
    
    public void atualizarTabela() {
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tabelaMotoristas.getModel();

        modelo.setNumRows(0);
        
        for (Motorista m : motoristaDb.listarTodos()) {
            String dadosVeiculo = (m.getVeiculo() != null) ? m.getVeiculo().getPlaca() + " - " + m.getVeiculo().getModelo() : "Nenhum";
            
            modelo.addRow(new Object[]{
                m.getId(),
                m.getNome(),
                m.getEmail(),
                "********", // Senha
                m.getCnh(),
                dadosVeiculo
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaMotoristas = new javax.swing.JTable();
        btnNovo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tabelaMotoristas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Email", "Senha", "Cnh", "Veiculo"
            }
        ));
        jScrollPane1.setViewportView(tabelaMotoristas);

        btnNovo.setText("Novo");
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 609, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(btnNovo)
                .addGap(146, 146, 146)
                .addComponent(btnEditar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnExcluir)
                .addGap(53, 53, 53))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 518, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnNovo)
                        .addComponent(btnEditar))
                    .addComponent(btnExcluir))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed

        TelaRegistroMotorista registro = new TelaRegistroMotorista(null, true, null);
        registro.setLocationRelativeTo(this);
        registro.setVisible(true);

        atualizarTabela();
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
                                      
        int linhaSelecionada = tabelaMotoristas.getSelectedRow();

        if (linhaSelecionada >= 0) {
            int idMotorista = (int) tabelaMotoristas.getValueAt(linhaSelecionada, 0);

            Motorista motoristaSelecionado = motoristaDb.buscarPorId(idMotorista);

            TelaRegistroMotorista registro = new TelaRegistroMotorista(null, true, motoristaSelecionado);
            registro.setLocationRelativeTo(this);
            registro.setVisible(true);

            atualizarTabela();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um motorista na tabela para editar.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int linhaSelecionada = tabelaMotoristas.getSelectedRow();

        if (linhaSelecionada >= 0) {
            int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
                this, 
                "Tem certeza que deseja excluir este motorista?", 
                "Confirmar Exclusão", 
                javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
                int idMotorista = (int) tabelaMotoristas.getValueAt(linhaSelecionada, 0);
                
                boolean excluido = motoristaDb.remover(idMotorista); 

                if (excluido) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Motorista excluído com sucesso!");
                    atualizarTabela();
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir motorista do banco de dados.");
                }
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um motorista na tabela para excluir.");
        }
    }//GEN-LAST:event_btnExcluirActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaMotoristas;
    // End of variables declaration//GEN-END:variables
}
