/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package aplicacao;

import dao.DAOAgendamento;
import dao.DAOCliente;
import dao.DAOPet;
import dao.DAOTipoPet;
import dao.DAOFactory;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Agendamento;
import modelo.Cliente;
import modelo.Pet;
import modelo.TipoPet;
import modelo.Usuario;
import util.Formatadores;
import util.Validadores;

/**
 *
 * @author Guima
 */
public class frmCliente extends javax.swing.JFrame {

    private Usuario usuarioLogado;
    private Cliente clienteLogado;
    private boolean editandoDados = false;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmCliente.class.getName());

    /**
     * Creates new form frmCliente
     */
    public frmCliente() {
        initComponents();

        txtTelefone.setFormatterFactory(
                Formatadores.celular()
        );

        tblPets.getTableHeader().setReorderingAllowed(false);

        tblPets.getColumnModel().getColumn(3).setMinWidth(0);
        tblPets.getColumnModel().getColumn(3).setMaxWidth(0);
        tblPets.getColumnModel().getColumn(3).setPreferredWidth(0);

        getContentPane().setBackground(
                new java.awt.Color(225, 242, 232)
        );

        setSize(650, 600);
        setLocationRelativeTo(null);

        txtNome.setEditable(false);
        txtTelefone.setEditable(false);
        txtLogin.setEditable(false);

        btnSair.addActionListener(e -> sair());

        addWindowFocusListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowGainedFocus(java.awt.event.WindowEvent e) {
                if (clienteLogado != null) {
                    carregarPets();
                }
            }
        });
    }

    public frmCliente(Usuario usuario) {
        this();

        this.usuarioLogado = usuario;

        carregarCliente();
        carregarPets();
    }

    private void sair() {

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente sair?",
                "Sair",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {

            frmLogin login = new frmLogin();
            login.setLocationRelativeTo(this);
            login.setVisible(true);

            this.dispose();
        }
    }

    private void carregarCliente() {

        try {

            DAOCliente daoCliente = DAOFactory.criarDAOCliente();

            List<Cliente> clientes = daoCliente.listar();

            for (Cliente cliente : clientes) {

                if (cliente.getUsuario() != null
                        && cliente.getUsuario().getId() == usuarioLogado.getId()) {

                    clienteLogado = cliente;

                    txtNome.setText(cliente.getNome());
                    txtTelefone.setText(cliente.getTelefone());
                    txtLogin.setText(usuarioLogado.getLogin());

                    break;
                }
            }

            if (clienteLogado == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível localizar os dados do cliente.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível carregar os dados do cliente.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void carregarPets() {

        if (clienteLogado == null) {
            return;
        }

        DefaultTableModel modelo
                = (DefaultTableModel) tblPets.getModel();

        modelo.setRowCount(0);

        try {

            DAOPet daoPet = DAOFactory.criarDAOPet();
            DAOTipoPet daoTipoPet = DAOFactory.criarDAOTipoPet();
            DAOAgendamento daoAgendamento
                    = DAOFactory.criarDAOAgendamento();

            List<Pet> pets = daoPet.listar();
            List<TipoPet> tipos = daoTipoPet.listar();
            List<Agendamento> agendamentos
                    = daoAgendamento.listar();

            for (Pet pet : pets) {

                if (pet.getCliente() == null
                        || pet.getCliente().getId()
                        != clienteLogado.getId()) {

                    continue;
                }

                String nomeTipo = "";

                for (TipoPet tipo : tipos) {

                    if (pet.getTipoPet() != null
                            && tipo.getId()
                            == pet.getTipoPet().getId()) {

                        nomeTipo = tipo.getNome();
                        break;
                    }
                }

                int quantidadeAgendamentos = 0;

                for (Agendamento agendamento : agendamentos) {

                    if (agendamento.getPet() != null
                            && agendamento.getPet().getId()
                            == pet.getId()) {

                        quantidadeAgendamentos++;
                    }
                }

                modelo.addRow(new Object[]{
                    pet.getNome(),
                    nomeTipo,
                    quantidadeAgendamentos,
                    pet.getId()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível carregar os pets.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblMeusDados = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblLogin = new javax.swing.JLabel();
        txtLogin = new javax.swing.JTextField();
        btnEditarDados = new javax.swing.JButton();
        btnAlterarSenha = new javax.swing.JButton();
        lblMeusPets = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPets = new javax.swing.JTable();
        btnAdicionarPet = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        lblTelefone = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JFormattedTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pet Shop - Área do Cliente");
        setMaximumSize(new java.awt.Dimension(650, 600));
        setMinimumSize(new java.awt.Dimension(650, 600));
        setPreferredSize(new java.awt.Dimension(650, 600));
        setResizable(false);
        setSize(new java.awt.Dimension(650, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(30, 120, 80));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("PET SHOP");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 20, 300, 40));

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(80, 80, 80));
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("Área do Cliente");
        getContentPane().add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 60, 300, 25));

        lblMeusDados.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblMeusDados.setForeground(new java.awt.Color(30, 120, 80));
        lblMeusDados.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblMeusDados.setText("MEUS DADOS");
        getContentPane().add(lblMeusDados, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 200, 25));

        lblNome.setBackground(new java.awt.Color(51, 51, 51));
        lblNome.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblNome.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblNome.setText("Nome:");
        getContentPane().add(lblNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, 40, 20));

        txtNome.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        txtNome.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtNome.addActionListener(this::txtNomeActionPerformed);
        getContentPane().add(txtNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, 250, 30));

        lblLogin.setBackground(new java.awt.Color(51, 51, 51));
        lblLogin.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblLogin.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblLogin.setText("Login:");
        getContentPane().add(lblLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 200, 35, 20));

        txtLogin.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        txtLogin.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtLogin.addActionListener(this::txtLoginActionPerformed);
        getContentPane().add(txtLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 220, 250, 30));

        btnEditarDados.setBackground(new java.awt.Color(210, 235, 220));
        btnEditarDados.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        btnEditarDados.setForeground(new java.awt.Color(30, 100, 70));
        btnEditarDados.setText("EDITAR DADOS");
        btnEditarDados.addActionListener(this::btnEditarDadosActionPerformed);
        getContentPane().add(btnEditarDados, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 214, 120, 36));

        btnAlterarSenha.setBackground(new java.awt.Color(210, 235, 220));
        btnAlterarSenha.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        btnAlterarSenha.setForeground(new java.awt.Color(30, 100, 70));
        btnAlterarSenha.setText("ALTERAR SENHA");
        btnAlterarSenha.addActionListener(this::btnAlterarSenhaActionPerformed);
        getContentPane().add(btnAlterarSenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 214, 120, 36));

        lblMeusPets.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblMeusPets.setForeground(new java.awt.Color(30, 120, 80));
        lblMeusPets.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblMeusPets.setText("MEUS PETS");
        getContentPane().add(lblMeusPets, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 305, 200, 25));

        tblPets.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        tblPets.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Pet", "Tipo", "Agendamentos", "ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPets.setRowHeight(30);
        tblPets.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblPets.setShowGrid(true);
        tblPets.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPetsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPets);
        if (tblPets.getColumnModel().getColumnCount() > 0) {
            tblPets.getColumnModel().getColumn(0).setResizable(false);
            tblPets.getColumnModel().getColumn(0).setPreferredWidth(250);
            tblPets.getColumnModel().getColumn(1).setResizable(false);
            tblPets.getColumnModel().getColumn(1).setPreferredWidth(180);
            tblPets.getColumnModel().getColumn(2).setResizable(false);
            tblPets.getColumnModel().getColumn(2).setPreferredWidth(120);
            tblPets.getColumnModel().getColumn(3).setResizable(false);
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 335, 550, 150));

        btnAdicionarPet.setBackground(new java.awt.Color(30, 120, 80));
        btnAdicionarPet.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        btnAdicionarPet.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionarPet.setText("+ ADICIONAR PET");
        btnAdicionarPet.addActionListener(this::btnAdicionarPetActionPerformed);
        getContentPane().add(btnAdicionarPet, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 505, 160, 36));

        btnSair.setBackground(new java.awt.Color(210, 235, 220));
        btnSair.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        btnSair.setForeground(new java.awt.Color(30, 100, 70));
        btnSair.setText("SAIR");
        getContentPane().add(btnSair, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 505, 120, 36));

        lblTelefone.setBackground(new java.awt.Color(51, 51, 51));
        lblTelefone.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblTelefone.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTelefone.setText("Telefone:");
        getContentPane().add(lblTelefone, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 130, 55, 20));

        txtTelefone.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtTelefone.addActionListener(this::txtTelefoneActionPerformed);
        getContentPane().add(txtTelefone, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 150, 250, 30));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeActionPerformed

    private void txtLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLoginActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLoginActionPerformed

    private void btnAdicionarPetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarPetActionPerformed
        frmPet telaPet = new frmPet(clienteLogado, this);

        telaPet.setLocationRelativeTo(this);
        telaPet.setVisible(true);

        this.setVisible(false);
    }//GEN-LAST:event_btnAdicionarPetActionPerformed

    private void btnEditarDadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarDadosActionPerformed
        if (!editandoDados) {

            editandoDados = true;

            txtNome.setEditable(true);
            txtTelefone.setEditable(true);

            btnEditarDados.setText("SALVAR DADOS");

            txtNome.requestFocus();

            return;
        }

        String nome = txtNome.getText().trim();
        String telefone = txtTelefone.getText().trim();

        String telefoneNumeros
                = telefone.replaceAll("\\D", "");

        if (nome.isEmpty() || telefoneNumeros.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Preencha nome e telefone.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!Validadores.telefone(telefone)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe um telefone válido.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            txtTelefone.requestFocus();
            return;
        }

        clienteLogado.setNome(nome);
        clienteLogado.setTelefone(telefone);

        try {

            DAOCliente daoCliente = DAOFactory.criarDAOCliente();

            int resultado = daoCliente.editar(clienteLogado);

            if (resultado > 0) {

                editandoDados = false;

                txtNome.setEditable(false);
                txtTelefone.setEditable(false);

                btnEditarDados.setText("EDITAR DADOS");

                JOptionPane.showMessageDialog(
                        this,
                        "Dados atualizados com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível atualizar os dados.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar os dados.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }//GEN-LAST:event_btnEditarDadosActionPerformed

    private void btnAlterarSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarSenhaActionPerformed
        javax.swing.JPasswordField campoSenhaAtual
                = new javax.swing.JPasswordField();

        int resultadoAtual = JOptionPane.showConfirmDialog(
                this,
                campoSenhaAtual,
                "Digite sua senha atual",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (resultadoAtual != JOptionPane.OK_OPTION) {
            return;
        }

        String senhaAtual
                = new String(campoSenhaAtual.getPassword());

        if (!senhaAtual.equals(usuarioLogado.getSenha())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Senha atual incorreta.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        javax.swing.JPasswordField campoNovaSenha
                = new javax.swing.JPasswordField();

        int resultadoNova = JOptionPane.showConfirmDialog(
                this,
                campoNovaSenha,
                "Digite a nova senha",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (resultadoNova != JOptionPane.OK_OPTION) {
            return;
        }

        String novaSenha
                = new String(campoNovaSenha.getPassword());

        if (novaSenha.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "A nova senha não pode ficar vazia.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        javax.swing.JPasswordField campoConfirmacao
                = new javax.swing.JPasswordField();

        int resultadoConfirmacao = JOptionPane.showConfirmDialog(
                this,
                campoConfirmacao,
                "Confirme a nova senha",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (resultadoConfirmacao != JOptionPane.OK_OPTION) {
            return;
        }

        String confirmacao
                = new String(campoConfirmacao.getPassword());

        if (!novaSenha.equals(confirmacao)) {

            JOptionPane.showMessageDialog(
                    this,
                    "As novas senhas não coincidem.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        usuarioLogado.setSenha(novaSenha);

        try {

            dao.DAOUsuario daoUsuario
                    = DAOFactory.criarDAOUsuario();

            int resultado
                    = daoUsuario.editar(usuarioLogado);

            if (resultado > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Senha alterada com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível alterar a senha.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao alterar a senha.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }    }//GEN-LAST:event_btnAlterarSenhaActionPerformed

    private void tblPetsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPetsMouseClicked
        if (evt.getClickCount() != 2) {
            return;
        }

        int linha = tblPets.getSelectedRow();

        if (linha < 0) {
            return;
        }

        int idPet = Integer.parseInt(
                tblPets.getValueAt(linha, 3).toString()
        );

        try {

            DAOPet daoPet = DAOFactory.criarDAOPet();

            List<Pet> pets = daoPet.listar();

            for (Pet pet : pets) {

                if (pet.getId() == idPet) {

                    frmPet telaPet = new frmPet(pet, this);

                    telaPet.setLocationRelativeTo(this);
                    telaPet.setVisible(true);

                    this.setVisible(false);

                    break;
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível abrir os dados do pet.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }//GEN-LAST:event_tblPetsMouseClicked

    private void txtTelefoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefoneActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new frmCliente().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarPet;
    private javax.swing.JButton btnAlterarSenha;
    private javax.swing.JButton btnEditarDados;
    private javax.swing.JButton btnSair;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblMeusDados;
    private javax.swing.JLabel lblMeusPets;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTelefone;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblPets;
    private javax.swing.JTextField txtLogin;
    private javax.swing.JTextField txtNome;
    private javax.swing.JFormattedTextField txtTelefone;
    // End of variables declaration//GEN-END:variables
}
