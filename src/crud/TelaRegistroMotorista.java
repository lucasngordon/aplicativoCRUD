
package crud;


public class TelaRegistroMotorista extends javax.swing.JDialog {

    private MotoristaDB motoristaDb = new MotoristaDB();
    private VeiculoDB veiculoDb  = new VeiculoDB();
    private Motorista motoristaExistente;
    
    public TelaRegistroMotorista(java.awt.Frame parent, boolean modal, Motorista motorista) {
        super(parent, modal);
        initComponents();
        this.motoristaExistente = motorista;
        
        carregarVeiculos();
        
        if (motoristaExistente != null){
            preencherCampos(motorista);

        }
    }
    
    private void carregarVeiculos() {
    cbVeiculos.removeAllItems(); 

    cbVeiculos.addItem(null); 

    java.util.List<Veiculo> listaVeiculos = veiculoDb.listarTodos();
    for (Veiculo v : listaVeiculos) {
        cbVeiculos.addItem(v);
    }
}
    
    private void preencherCampos(Motorista m) {
        txtNome.setText(m.getNome());
        txtEmail.setText(m.getEmail());
        txtSenha.setText(m.getSenha());
        cbCnh.setSelectedItem(m.getCnh());
        
        if (m.getVeiculo() != null) {
        for (int i = 0; i < cbVeiculos.getItemCount(); i++) {
            Veiculo v = (Veiculo) cbVeiculos.getItemAt(i);
            if (v != null && v.getPlaca().equals(m.getVeiculo().getPlaca())) {
                cbVeiculos.setSelectedIndex(i);
                break;
            }
        }
    }
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        btnSalvar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        txtSenha = new javax.swing.JPasswordField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cbCnh = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cbVeiculos = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("CADASTRO DE MOTORISTA");

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        jLabel3.setText("Nome");

        jLabel4.setText("Email");

        jLabel5.setText("Senha");

        jLabel6.setText("CNH");

        cbCnh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C", "D", "E", "AB" }));

        jLabel2.setText("Veiculo");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(33, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel4)
                                .addComponent(jLabel3))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel6)
                                .addComponent(jLabel5)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbCnh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                            .addComponent(btnSalvar)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(btnCancelar))
                                        .addComponent(txtSenha, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(cbVeiculos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbCnh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cbVeiculos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvar)
                    .addComponent(btnCancelar))
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        try {
        String nome = txtNome.getText().trim();
        String email = txtEmail.getText().trim();
        String senha = new String(txtSenha.getPassword()).trim();
        String cnh = cbCnh.getSelectedItem().toString();
        
        Veiculo veiculoSelecionado = (Veiculo) cbVeiculos.getSelectedItem();

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Todos os campos são obrigatórios.");
            return;
        }
        
        String regexEmail = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (!email.matches(regexEmail)) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Por favor, insira um e-mail válido.\nExemplo: usuario@email.com", 
                "E-mail Inválido", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        if (motoristaExistente == null) {
            Motorista novo = new Motorista(0, nome, email, senha, cnh, veiculoSelecionado);
            boolean salvo = motoristaDb.adicionar(novo);
            
            if (salvo) {
                javax.swing.JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
                this.dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao salvar o usuário no banco de dados.");
            }
            
        } else {
            motoristaExistente.setNome(nome);
            motoristaExistente.setEmail(email);
            motoristaExistente.setSenha(senha);
            motoristaExistente.setCnh(cnh);
            motoristaExistente.setVeiculo(veiculoSelecionado);
            
            boolean atualizado = motoristaDb.atualizar(motoristaExistente);
            if (atualizado) {
                javax.swing.JOptionPane.showMessageDialog(this, "Dados atualizados com sucesso!");
                this.dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Nenhuma alteração foi feita.");
            }
        }
        
    } catch (Exception e) {
    String errorMsg = e.getMessage();

    if (errorMsg != null && errorMsg.contains("UNIQUE constraint failed")) {
        if (errorMsg.contains("email")) { 
            javax.swing.JOptionPane.showMessageDialog(
                this, 
                "Este e-mail já está cadastrado em outra conta. Por favor, use outro e-mail.", 
                "E-mail Duplicado", 
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            txtEmail.requestFocus();
            
        } else if (errorMsg.contains("veiculo") || errorMsg.contains("placa")) {
            javax.swing.JOptionPane.showMessageDialog(
                this, 
                "Este veículo já está cadastrado no sistema.", 
                "Veículo Duplicado", 
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            
        } else {
            javax.swing.JOptionPane.showMessageDialog(
                this, 
                "Algum dos dados informados já está cadastrado.", 
                "Dado Duplicado", 
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }

    } else {
        javax.swing.JOptionPane.showMessageDialog(
            this, 
            "Ocorreu um erro inesperado: " + (errorMsg != null ? errorMsg : "Erro desconhecido"), 
            "Erro", 
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<String> cbCnh;
    private javax.swing.JComboBox<crud.Veiculo> cbVeiculos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    private javax.swing.JPasswordField txtSenha;
    // End of variables declaration//GEN-END:variables
}
