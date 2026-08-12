/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package aplicacao;

import dao.DAOFactory;
import java.util.ArrayList;
import java.util.List;
import modelo.Agendamento;
import modelo.Cliente;
import modelo.Funcionario;
import modelo.Pet;
import modelo.Servico;
import dao.DAOAgendamento;
import dao.DAOPet;
import dao.DAOCliente;
import dao.DAOServico;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Guima
 */
public class frmFuncionario extends javax.swing.JFrame {

    private Funcionario funcionario;
    private List<Agendamento> agendamentos = new ArrayList<>();
    private List<Servico> servicos = new ArrayList<>();
    private List<Pet> pets = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmFuncionario.class.getName());

    /**
     * Creates new form frmFuncionario
     */
    public frmFuncionario() {
        initComponents();

        tblAgendamentos.getTableHeader().setReorderingAllowed(false);

        getContentPane().setBackground(new java.awt.Color(225, 242, 232));

        setSize(750, 550);
        setLocationRelativeTo(null);
    }

    public frmFuncionario(Funcionario funcionario) {
        this();

        this.funcionario = funcionario;

        carregarDadosFuncionario();
        carregarAgendamentos();
    }

    private void carregarDadosFuncionario() {

        if (funcionario == null) {
            return;
        }

        txtNome.setText(funcionario.getNome());

        if (funcionario.getUsuario() != null) {
            txtLogin.setText(
                    funcionario.getUsuario().getLogin()
            );
        }

        txtNome.setEditable(false);
        txtLogin.setEditable(false);
    }

    public void carregarAgendamentos() {
        DefaultTableModel modelo
                = (DefaultTableModel) tblAgendamentos.getModel();

        modelo.setRowCount(0);

        agendamentos.clear();

        try {

            DAOAgendamento daoAgendamento
                    = DAOFactory.criarDAOAgendamento();

            DAOPet daoPet
                    = DAOFactory.criarDAOPet();

            DAOCliente daoCliente
                    = DAOFactory.criarDAOCliente();

            DAOServico daoServico
                    = DAOFactory.criarDAOServico();

            List<Agendamento> todosAgendamentos
                    = daoAgendamento.listar();

            pets = daoPet.listar();
            clientes = daoCliente.listar();
            servicos = daoServico.listar();

            DateTimeFormatter formato
                    = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            for (Agendamento agendamento : todosAgendamentos) {

                Pet pet = encontrarPet(
                        agendamento.getPet().getId()
                );

                Servico servico = encontrarServico(
                        agendamento.getServico().getId()
                );

                if (pet == null || servico == null) {
                    continue;
                }

                Cliente cliente = encontrarCliente(
                        pet.getCliente().getId()
                );

                if (cliente == null) {
                    continue;
                }

                pet.setCliente(cliente);

                agendamento.setPet(pet);
                agendamento.setServico(servico);

                agendamentos.add(agendamento);

                String data = "";

                if (agendamento.getData() != null) {
                    data = agendamento.getData()
                            .format(formato);
                }

                modelo.addRow(new Object[]{
                    pet.getNome(),
                    cliente.getNome(),
                    servico.getNome(),
                    data,
                    agendamento.getStatus()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível carregar os agendamentos.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private Cliente encontrarCliente(int id) {

        for (Cliente cliente : clientes) {

            if (cliente.getId() == id) {
                return cliente;
            }
        }

        return null;
    }

    private Pet encontrarPet(int id) {

        for (Pet pet : pets) {

            if (pet.getId() == id) {
                return pet;
            }
        }

        return null;
    }

    private Servico encontrarServico(int id) {

        for (Servico servico : servicos) {

            if (servico.getId() == id) {
                return servico;
            }
        }

        return null;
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
        lblAgendamentos = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAgendamentos = new javax.swing.JTable();
        btnAbrirAgendamento = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pet Shop - Área do Funcionário");
        setMaximumSize(new java.awt.Dimension(750, 550));
        setMinimumSize(new java.awt.Dimension(750, 550));
        setPreferredSize(new java.awt.Dimension(750, 550));
        setResizable(false);
        setSize(new java.awt.Dimension(750, 550));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(30, 120, 80));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("PET SHOP");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 20, 300, 40));

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(80, 80, 80));
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("Área do Funcionario");
        getContentPane().add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 60, 300, 25));

        lblMeusDados.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblMeusDados.setForeground(new java.awt.Color(30, 120, 80));
        lblMeusDados.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblMeusDados.setText("MEUS DADOS");
        getContentPane().add(lblMeusDados, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 200, 20));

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
        getContentPane().add(lblLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 130, 40, 20));

        txtLogin.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        txtLogin.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtLogin.addActionListener(this::txtLoginActionPerformed);
        getContentPane().add(txtLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 150, 250, 30));

        lblAgendamentos.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblAgendamentos.setForeground(new java.awt.Color(30, 120, 80));
        lblAgendamentos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAgendamentos.setText("AGENDAMENTOS");
        getContentPane().add(lblAgendamentos, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, 250, 20));

        tblAgendamentos.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        tblAgendamentos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Pet", "Cliente", "Serviço", "Data", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAgendamentos.setRowHeight(30);
        tblAgendamentos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblAgendamentos.setShowHorizontalLines(true);
        tblAgendamentos.setShowVerticalLines(true);
        jScrollPane1.setViewportView(tblAgendamentos);
        if (tblAgendamentos.getColumnModel().getColumnCount() > 0) {
            tblAgendamentos.getColumnModel().getColumn(0).setResizable(false);
            tblAgendamentos.getColumnModel().getColumn(0).setPreferredWidth(130);
            tblAgendamentos.getColumnModel().getColumn(1).setResizable(false);
            tblAgendamentos.getColumnModel().getColumn(1).setPreferredWidth(170);
            tblAgendamentos.getColumnModel().getColumn(2).setResizable(false);
            tblAgendamentos.getColumnModel().getColumn(2).setPreferredWidth(150);
            tblAgendamentos.getColumnModel().getColumn(3).setResizable(false);
            tblAgendamentos.getColumnModel().getColumn(3).setPreferredWidth(100);
            tblAgendamentos.getColumnModel().getColumn(4).setResizable(false);
            tblAgendamentos.getColumnModel().getColumn(4).setPreferredWidth(100);
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, 650, 170));

        btnAbrirAgendamento.setBackground(new java.awt.Color(30, 120, 80));
        btnAbrirAgendamento.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        btnAbrirAgendamento.setForeground(new java.awt.Color(255, 255, 255));
        btnAbrirAgendamento.setText("ABRIR AGENDAMENTO");
        btnAbrirAgendamento.addActionListener(this::btnAbrirAgendamentoActionPerformed);
        getContentPane().add(btnAbrirAgendamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 430, 180, 36));

        btnSair.setBackground(new java.awt.Color(210, 235, 220));
        btnSair.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        btnSair.setForeground(new java.awt.Color(30, 100, 70));
        btnSair.setText("SAIR");
        btnSair.addActionListener(this::btnSairActionPerformed);
        getContentPane().add(btnSair, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 430, 120, 36));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeActionPerformed

    private void txtLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLoginActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLoginActionPerformed

    private void btnAbrirAgendamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirAgendamentoActionPerformed

        int linha = tblAgendamentos.getSelectedRow();

        if (linha < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um agendamento.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Agendamento agendamento
                = agendamentos.get(linha);

        frmAgendamento telaAgendamento
                = new frmAgendamento(
                        agendamento,
                        funcionario,
                        this
                );

        telaAgendamento.setLocationRelativeTo(this);
        telaAgendamento.setVisible(true);

        this.setVisible(false);    }//GEN-LAST:event_btnAbrirAgendamentoActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        frmLogin login = new frmLogin();

        login.setLocationRelativeTo(this);
        login.setVisible(true);

        this.dispose();    }//GEN-LAST:event_btnSairActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new frmFuncionario().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirAgendamento;
    private javax.swing.JButton btnSair;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAgendamentos;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblMeusDados;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblAgendamentos;
    private javax.swing.JTextField txtLogin;
    private javax.swing.JTextField txtNome;
    // End of variables declaration//GEN-END:variables
}
