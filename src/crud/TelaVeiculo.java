package crud;


public class TelaVeiculo extends javax.swing.JDialog {

    private VeiculoDB veiculoDb = new VeiculoDB();

    public TelaVeiculo(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        atualizarTabela();
    }
    
    public void atualizarTabela() {
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tabelaVeiculos.getModel();

        modelo.setNumRows(0);

        for (Veiculo v : veiculoDb.listarTodos()) {
            modelo.addRow(new Object[]{
                v.getPlaca(),
                v.getModelo()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaVeiculos = new javax.swing.JTable();
        btnNovo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tabelaVeiculos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Placa", "Modelo"
            }
        ));
        jScrollPane1.setViewportView(tabelaVeiculos);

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
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addComponent(btnNovo)
                .addGap(98, 98, 98)
                .addComponent(btnEditar)
                .addGap(96, 96, 96)
                .addComponent(btnExcluir)
                .addContainerGap(107, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNovo)
                    .addComponent(btnEditar)
                    .addComponent(btnExcluir))
                .addGap(0, 14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        TelaRegistroVeiculo form = new TelaRegistroVeiculo(null, true, null);
        form.setLocationRelativeTo(this);
        form.setVisible(true);

        atualizarTabela();
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int linhaSelecionada = tabelaVeiculos.getSelectedRow();

        if (linhaSelecionada >= 0) {
            int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
                this, 
                "Tem certeza que deseja excluir este veículo?", 
                "Confirmar Exclusão", 
                javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
                String placaVeiculo = tabelaVeiculos.getValueAt(linhaSelecionada, 0).toString();
               
                boolean excluido = veiculoDb.remover(placaVeiculo); 

                if (excluido) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Veículo excluído com sucesso!");
                    atualizarTabela();
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir veículo do banco de dados.");
                }
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um veículo na tabela para excluir.");
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        int linhaSelecionada = tabelaVeiculos.getSelectedRow();

        if (linhaSelecionada >= 0) {
            String placaVeiculo = tabelaVeiculos.getValueAt(linhaSelecionada, 0).toString();
            
            Veiculo veiculoSelecionado = veiculoDb.buscarPorPlaca(placaVeiculo);

            TelaRegistroVeiculo registro = new TelaRegistroVeiculo(null, true, veiculoSelecionado);
            registro.setLocationRelativeTo(this);
            registro.setVisible(true);

            atualizarTabela();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um veículo na tabela para editar.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaVeiculos;
    // End of variables declaration//GEN-END:variables
}
