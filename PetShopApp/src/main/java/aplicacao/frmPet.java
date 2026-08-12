/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package aplicacao;

import dao.DAOFactory;
import dao.DAOPet;
import dao.DAORaca;
import dao.DAOTipoPet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Cliente;
import modelo.Pet;
import modelo.Raca;
import modelo.TipoPet;
import dao.DAOAgendamento;
import dao.DAOServico;
import java.time.format.DateTimeFormatter;
import javax.swing.table.DefaultTableModel;
import modelo.Agendamento;
import modelo.Servico;

/**
 *
 * @author Guima
 */
public class frmPet extends javax.swing.JFrame {

    private Cliente cliente;
    private Pet pet;
    private frmCliente telaCliente;
    private boolean editando = false;

    private List<TipoPet> tipos = new ArrayList<>();
    private List<Raca> racas = new ArrayList<>();
    private List<Agendamento> agendamentos = new ArrayList<>();
    private List<Servico> servicos = new ArrayList<>();

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmPet.class.getName());

    /**
     * Creates new form frmPet
     */
    public frmPet() {
        initComponents();

        setDefaultCloseOperation(
                javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE
        );

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                voltar();
            }
        });

        tblAgendamentos.getTableHeader().setReorderingAllowed(false);

        getContentPane().setBackground(
                new java.awt.Color(225, 242, 232)
        );
        javax.swing.table.DefaultTableModel modelo
                = (javax.swing.table.DefaultTableModel) tblAgendamentos.getModel();

        modelo.addColumn("ID");

        tblAgendamentos.getColumnModel().getColumn(2).setMinWidth(0);
        tblAgendamentos.getColumnModel().getColumn(2).setMaxWidth(0);
        tblAgendamentos.getColumnModel().getColumn(2).setPreferredWidth(0);
    }

    public frmPet(Cliente cliente, frmCliente telaCliente) {
        this();

        this.cliente = cliente;
        this.telaCliente = telaCliente;

        carregarTipos();

        txtNome.setEditable(true);
        cmbTipo.setEnabled(true);
        cmbRaca.setEnabled(true);

        btnEditarPet.setText("SALVAR PET");
        btnNovoAgendamento.setEnabled(false);
    }

    public frmPet(Pet pet, frmCliente telaCliente) {
        this();

        this.pet = pet;
        this.cliente = pet.getCliente();
        this.telaCliente = telaCliente;

        carregarTipos();
        carregarPet();
        carregarAgendamentos();

        txtNome.setEditable(false);
        cmbTipo.setEnabled(false);
        cmbRaca.setEnabled(false);

        btnEditarPet.setText("EDITAR PET");
        btnNovoAgendamento.setEnabled(true);
    }

    void carregarAgendamentos() {

        if (pet == null) {
            return;
        }

        DefaultTableModel modelo
                = (DefaultTableModel) tblAgendamentos.getModel();

        modelo.setRowCount(0);

        agendamentos.clear();

        try {

            DAOAgendamento daoAgendamento
                    = DAOFactory.criarDAOAgendamento();

            DAOServico daoServico
                    = DAOFactory.criarDAOServico();

            servicos = daoServico.listar();

            List<Agendamento> todos
                    = daoAgendamento.listar();

            DateTimeFormatter formato
                    = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            for (Agendamento agendamento : todos) {

                if (agendamento.getPet() == null) {
                    continue;
                }

                if (agendamento.getPet().getId() != pet.getId()) {
                    continue;
                }

                agendamentos.add(agendamento);

                String nomeServico = "";

                if (agendamento.getServico() != null) {

                    for (Servico servico : servicos) {

                        if (servico.getId()
                                == agendamento.getServico().getId()) {

                            nomeServico = servico.getNome();
                            break;
                        }
                    }
                }

                String data = "";

                if (agendamento.getData() != null) {
                    data = agendamento.getData().format(formato);
                }

                modelo.addRow(new Object[]{
                    nomeServico,
                    data,
                    agendamento.getId()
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

    private void carregarTipos() {

        DAOTipoPet daoTipoPet = DAOFactory.criarDAOTipoPet();

        tipos = daoTipoPet.listar();

        cmbTipo.removeAllItems();

        for (TipoPet tipo : tipos) {
            cmbTipo.addItem(tipo.getNome());
        }

        if (!tipos.isEmpty()) {
            cmbTipo.setSelectedIndex(0);
            carregarRacas();
        }
    }

    private void carregarRacas() {

        cmbRaca.removeAllItems();
        racas.clear();

        int indice = cmbTipo.getSelectedIndex();

        if (indice < 0 || indice >= tipos.size()) {
            return;
        }

        TipoPet tipoSelecionado = tipos.get(indice);

        DAORaca daoRaca = DAOFactory.criarDAORaca();

        List<Raca> todasRacas = daoRaca.listar();

        for (Raca raca : todasRacas) {

            if (raca.getTipoPet() != null
                    && raca.getTipoPet().getId() == tipoSelecionado.getId()) {

                racas.add(raca);
                cmbRaca.addItem(raca.getNome());
            }
        }
    }

    private void carregarPet() {

        if (pet == null) {
            return;
        }

        txtNome.setText(pet.getNome());

        for (int i = 0; i < tipos.size(); i++) {

            if (tipos.get(i).getId() == pet.getTipoPet().getId()) {
                cmbTipo.setSelectedIndex(i);
                break;
            }
        }

        carregarRacas();

        for (int i = 0; i < racas.size(); i++) {

            if (racas.get(i).getId() == pet.getRaca().getId()) {
                cmbRaca.setSelectedIndex(i);
                break;
            }
        }
    }

    private void salvarNovoPet() {

        String nome = txtNome.getText().trim();

        if (nome.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe o nome do pet.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int indiceTipo = cmbTipo.getSelectedIndex();
        int indiceRaca = cmbRaca.getSelectedIndex();

        if (indiceTipo < 0 || indiceRaca < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione o tipo e a raça do pet.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Pet novoPet = new Pet();

        novoPet.setNome(nome);
        novoPet.setTipoPet(tipos.get(indiceTipo));
        novoPet.setRaca(racas.get(indiceRaca));
        novoPet.setCliente(cliente);

        DAOPet daoPet = DAOFactory.criarDAOPet();

        int resultado = daoPet.inserir(novoPet);

        if (resultado > 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pet cadastrado com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            voltar();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível cadastrar o pet.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void salvarEdicao() {

        String nome = txtNome.getText().trim();

        if (nome.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe o nome do pet.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int indiceTipo = cmbTipo.getSelectedIndex();
        int indiceRaca = cmbRaca.getSelectedIndex();

        if (indiceTipo < 0 || indiceRaca < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione o tipo e a raça do pet.",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        pet.setNome(nome);
        pet.setTipoPet(tipos.get(indiceTipo));
        pet.setRaca(racas.get(indiceRaca));

        DAOPet daoPet = DAOFactory.criarDAOPet();

        int resultado = daoPet.editar(pet);

        if (resultado > 0) {

            editando = false;

            txtNome.setEditable(false);
            cmbTipo.setEnabled(false);
            cmbRaca.setEnabled(false);

            btnEditarPet.setText("EDITAR PET");

            JOptionPane.showMessageDialog(
                    this,
                    "Pet atualizado com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível atualizar o pet.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void voltar() {

        if (telaCliente != null) {
            telaCliente.setVisible(true);
        }

        dispose();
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
        cmbTipo = new javax.swing.JComboBox<>();
        lblTipo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cmbRaca = new javax.swing.JComboBox<>();
        btnEditarPet = new javax.swing.JButton();
        lblAgendamentos = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAgendamentos = new javax.swing.JTable();
        btnNovoAgendamento = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pet Shop - Meu Pe");
        setMaximumSize(new java.awt.Dimension(600, 600));
        setMinimumSize(new java.awt.Dimension(600, 600));
        setPreferredSize(new java.awt.Dimension(600, 600));
        setResizable(false);
        setSize(new java.awt.Dimension(600, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(30, 120, 80));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("PET SHOP");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 20, 300, 40));

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(80, 80, 80));
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("Meu Pet");
        getContentPane().add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 300, 25));

        lblMeusDados.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblMeusDados.setForeground(new java.awt.Color(30, 120, 80));
        lblMeusDados.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblMeusDados.setText("DADOS DO PET");
        getContentPane().add(lblMeusDados, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 105, 200, 25));

        lblNome.setBackground(new java.awt.Color(51, 51, 51));
        lblNome.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblNome.setText("Nome:");
        getContentPane().add(lblNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 135, 40, 20));

        txtNome.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtNome.addActionListener(this::txtNomeActionPerformed);
        getContentPane().add(txtNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 155, 250, 30));

        cmbTipo.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbTipo.addActionListener(this::cmbTipoActionPerformed);
        getContentPane().add(cmbTipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 155, 200, 30));

        lblTipo.setBackground(new java.awt.Color(51, 51, 51));
        lblTipo.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblTipo.setText("Tipo:");
        getContentPane().add(lblTipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 135, 30, 20));

        jLabel1.setBackground(new java.awt.Color(51, 51, 51));
        jLabel1.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel1.setText("Raça:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 205, 35, 20));

        cmbRaca.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        cmbRaca.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(cmbRaca, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 225, 250, 30));

        btnEditarPet.setBackground(new java.awt.Color(210, 235, 220));
        btnEditarPet.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        btnEditarPet.setForeground(new java.awt.Color(30, 100, 70));
        btnEditarPet.setText("EDITAR PET");
        btnEditarPet.addActionListener(this::btnEditarPetActionPerformed);
        getContentPane().add(btnEditarPet, new org.netbeans.lib.awtextra.AbsoluteConstraints(365, 219, 120, 36));

        lblAgendamentos.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblAgendamentos.setForeground(new java.awt.Color(30, 120, 80));
        lblAgendamentos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAgendamentos.setText("AGENDAMENTOS");
        getContentPane().add(lblAgendamentos, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 285, 200, 25));

        tblAgendamentos.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        tblAgendamentos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Serviço", "Data"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAgendamentos.setRowHeight(30);
        tblAgendamentos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblAgendamentos.setShowHorizontalLines(true);
        tblAgendamentos.setShowVerticalLines(true);
        tblAgendamentos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAgendamentosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblAgendamentos);
        if (tblAgendamentos.getColumnModel().getColumnCount() > 0) {
            tblAgendamentos.getColumnModel().getColumn(0).setResizable(false);
            tblAgendamentos.getColumnModel().getColumn(0).setPreferredWidth(300);
            tblAgendamentos.getColumnModel().getColumn(1).setResizable(false);
            tblAgendamentos.getColumnModel().getColumn(1).setPreferredWidth(150);
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 315, 450, 150));

        btnNovoAgendamento.setBackground(new java.awt.Color(30, 120, 80));
        btnNovoAgendamento.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        btnNovoAgendamento.setForeground(new java.awt.Color(255, 255, 255));
        btnNovoAgendamento.setText("+ NOVO AGENDAMENTO");
        btnNovoAgendamento.addActionListener(this::btnNovoAgendamentoActionPerformed);
        getContentPane().add(btnNovoAgendamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 485, 190, 36));

        btnVoltar.setBackground(new java.awt.Color(210, 235, 220));
        btnVoltar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(30, 100, 70));
        btnVoltar.setText("VOLTAR");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);
        getContentPane().add(btnVoltar, new org.netbeans.lib.awtextra.AbsoluteConstraints(405, 485, 120, 36));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeActionPerformed

    private void btnEditarPetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarPetActionPerformed

        if (pet == null) {
            salvarNovoPet();
            return;
        }

        if (!editando) {

            editando = true;

            txtNome.setEditable(true);
            cmbTipo.setEnabled(true);
            cmbRaca.setEnabled(true);

            btnEditarPet.setText("SALVAR PET");

            txtNome.requestFocus();

            return;
        }

        salvarEdicao();
    }//GEN-LAST:event_btnEditarPetActionPerformed

    private void btnNovoAgendamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoAgendamentoActionPerformed
        if (pet == null) {
            return;
        }

        frmAgendamento telaAgendamento
                = new frmAgendamento(pet, this);

        telaAgendamento.setLocationRelativeTo(this);
        telaAgendamento.setVisible(true);

        this.setVisible(false);
    }//GEN-LAST:event_btnNovoAgendamentoActionPerformed

    private void cmbTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoActionPerformed
        carregarRacas();    }//GEN-LAST:event_cmbTipoActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        voltar();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void tblAgendamentosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAgendamentosMouseClicked
        if (evt.getClickCount() != 2) {
            return;
        }

        int linha = tblAgendamentos.getSelectedRow();

        if (linha < 0) {
            return;
        }

        int idAgendamento = Integer.parseInt(
                tblAgendamentos.getValueAt(linha, 2).toString()
        );

        for (Agendamento agendamento : agendamentos) {

            if (agendamento.getId() == idAgendamento) {

                agendamento.setPet(pet);

                frmAgendamento telaAgendamento
                        = new frmAgendamento(agendamento, this);

                telaAgendamento.setLocationRelativeTo(this);
                telaAgendamento.setVisible(true);

                this.setVisible(false);

                break;
            }
        }    }//GEN-LAST:event_tblAgendamentosMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new frmPet().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarPet;
    private javax.swing.JButton btnNovoAgendamento;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> cmbRaca;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAgendamentos;
    private javax.swing.JLabel lblMeusDados;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblAgendamentos;
    private javax.swing.JTextField txtNome;
    // End of variables declaration//GEN-END:variables
}
