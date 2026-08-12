/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package aplicacao;

import dao.DAOFactory;
import dao.DAOAgendamento;
import dao.DAOServico;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Agendamento;
import modelo.Pet;
import modelo.Servico;
import util.Formatadores;
import util.Validadores;
import modelo.Funcionario;

/**
 *
 * @author Guima
 */
public class frmAgendamento extends javax.swing.JFrame {

    private Pet pet;
    private Agendamento agendamento;
    private frmPet telaPet;
    private List<Servico> servicos = new ArrayList<>();
    private boolean editando = false;
    private Funcionario funcionario;
    private frmFuncionario telaFuncionario;
    private boolean modoFuncionario = false;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmAgendamento.class.getName());

    /**
     * Creates new form frmAngendamento
     */
    private void salvarStatusFuncionario() {

        try {

            if (agendamento == null) {
                return;
            }

            String status
                    = (String) cmbStatus.getSelectedItem();

            if (status == null || status.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecione um status.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            agendamento.setStatus(status);
            agendamento.setFuncionario(funcionario);

            DAOAgendamento daoAgendamento
                    = DAOFactory.criarDAOAgendamento();

            int resultado
                    = daoAgendamento.editar(agendamento);

            if (resultado > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Status atualizado com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE
                );

                if (telaFuncionario != null) {
                    telaFuncionario.carregarAgendamentos();
                    telaFuncionario.setVisible(true);
                }

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível atualizar o status.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar o status.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    public frmAgendamento() {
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

        txtData.setFormatterFactory(
                Formatadores.data()
        );

        txtHora.setFormatterFactory(
                Formatadores.hora()
        );

        getContentPane().setBackground(new java.awt.Color(225, 242, 232));
        txtPet.setEditable(false);
        cmbStatus.setEnabled(false);

    }

    public frmAgendamento(Pet pet, frmPet telaPet) {
        this();

        this.pet = pet;
        this.telaPet = telaPet;

        txtPet.setText(pet.getNome());

        carregarServicos();

        if (!servicos.isEmpty()) {
            cmbServico.setSelectedIndex(0);
        }

        txtPet.setEditable(false);
        cmbServico.setEnabled(true);
        txtData.setEditable(true);
        txtHora.setEditable(true);
        txtValor.setEditable(false);
        txtDescricao.setEditable(false);
        cmbStatus.setEnabled(false);

        cmbStatus.removeAllItems();
        cmbStatus.addItem("Pendente");
        cmbStatus.setSelectedItem("Pendente");

        btnSalvar.setText("SALVAR AGENDAMENTO");
    }

    public frmAgendamento(Agendamento agendamento, frmPet telaPet) {
        this();

        this.agendamento = agendamento;
        this.pet = agendamento.getPet();
        this.telaPet = telaPet;

        txtPet.setText(
                pet != null
                        ? pet.getNome()
                        : ""
        );

        carregarServicos();
        preencherAgendamento();

        txtPet.setEditable(false);
        cmbServico.setEnabled(false);
        txtData.setEditable(false);
        txtHora.setEditable(false);
        txtValor.setEditable(false);
        txtDescricao.setEditable(false);
        cmbStatus.setEnabled(false);

        btnSalvar.setText("EDITAR AGENDAMENTO");
    }

    public frmAgendamento(
            Agendamento agendamento,
            Funcionario funcionario,
            frmFuncionario telaFuncionario) {

        this();

        this.agendamento = agendamento;
        this.funcionario = funcionario;
        this.telaFuncionario = telaFuncionario;
        this.modoFuncionario = true;

        this.pet = agendamento.getPet();

        txtPet.setText(
                pet != null
                        ? pet.getNome()
                        : ""
        );

        carregarServicos();
        preencherAgendamento();

        txtPet.setEditable(false);
        cmbServico.setEnabled(false);
        txtData.setEditable(false);
        txtHora.setEditable(false);
        txtValor.setEditable(false);
        txtDescricao.setEditable(false);

        cmbStatus.setEnabled(true);

        btnSalvar.setText("SALVAR STATUS");
    }

    private void preencherAgendamento() {

        if (agendamento == null) {
            return;
        }

        if (agendamento.getData() != null) {

            txtData.setText(
                    agendamento.getData()
                            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            );

            txtHora.setText(
                    agendamento.getData()
                            .format(DateTimeFormatter.ofPattern("HH:mm"))
            );
        }

        cmbStatus.removeAllItems();
        cmbStatus.addItem("Pendente");
        cmbStatus.addItem("Confirmado");
        cmbStatus.addItem("Concluido");
        cmbStatus.addItem("Cancelado");

        cmbStatus.setSelectedItem(
                agendamento.getStatus()
        );

        if (agendamento.getServico() != null) {

            txtValor.setText(
                    String.format(
                            java.util.Locale.US,
                            "%.2f",
                            agendamento.getServico().getValor()
                    )
            );

            txtDescricao.setText(
                    agendamento.getServico().getDescricao()
            );

            for (int i = 0; i < servicos.size(); i++) {

                if (servicos.get(i).getId()
                        == agendamento.getServico().getId()) {

                    cmbServico.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void carregarServicos() {

        DAOServico daoServico
                = DAOFactory.criarDAOServico();

        servicos = daoServico.listar();

        cmbServico.removeAllItems();

        for (Servico servico : servicos) {
            cmbServico.addItem(servico.getNome());
        }
    }

    private void salvarAgendamento() {

        try {

            if (pet == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível identificar o pet.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            if (cmbServico.getSelectedIndex() < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecione um serviço.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            String dataTexto = txtData.getText().trim();
            String horaTexto = txtHora.getText().trim();

            if (dataTexto.isEmpty()
                    || dataTexto.equals("DD/MM/AAAA")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe a data.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE
                );

                txtData.requestFocus();
                return;
            }

            if (!Validadores.data(dataTexto)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe uma data válida no formato DD/MM/AAAA.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE
                );

                txtData.requestFocus();
                return;
            }

            if (horaTexto.isEmpty()
                    || horaTexto.equals("HH:MM")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe a hora.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE
                );

                txtHora.requestFocus();
                return;
            }

            if (!Validadores.hora(horaTexto)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe uma hora válida no formato HH:MM.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE
                );

                txtHora.requestFocus();
                return;
            }

            LocalDate data = LocalDate.parse(
                    dataTexto,
                    DateTimeFormatter.ofPattern("dd/MM/yyyy")
            );

            LocalTime hora = LocalTime.parse(
                    horaTexto,
                    DateTimeFormatter.ofPattern("HH:mm")
            );

            LocalDateTime dataHora
                    = LocalDateTime.of(data, hora);

            Servico servico
                    = servicos.get(cmbServico.getSelectedIndex());

            DAOAgendamento daoAgendamento
                    = DAOFactory.criarDAOAgendamento();

            if (agendamento == null) {

                Agendamento novo = new Agendamento();

                novo.setData(dataHora);
                novo.setStatus("Pendente");
                novo.setPet(pet);
                novo.setServico(servico);
                novo.setFuncionario(null);

                int resultado
                        = daoAgendamento.inserir(novo);

                if (resultado > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Agendamento criado com sucesso!",
                            "Sucesso",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    voltar();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Não foi possível criar o agendamento.",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else {

                agendamento.setData(dataHora);
                agendamento.setPet(pet);
                agendamento.setServico(servico);

                int resultado
                        = daoAgendamento.editar(agendamento);

                if (resultado > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Agendamento atualizado com sucesso!",
                            "Sucesso",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    voltar();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Não foi possível atualizar o agendamento.",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data ou hora inválida.\n\n"
                    + "Data: dd/MM/aaaa\n"
                    + "Hora: HH:mm",
                    "Atenção",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar o agendamento.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void voltar() {

        if (modoFuncionario) {

            if (telaFuncionario != null) {
                telaFuncionario.setVisible(true);
            }

            dispose();
            return;
        }

        if (telaPet != null) {

            telaPet.carregarAgendamentos();
            telaPet.setVisible(true);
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
        lblDadosAngendamento = new javax.swing.JLabel();
        lblPet = new javax.swing.JLabel();
        txtPet = new javax.swing.JTextField();
        lblServico = new javax.swing.JLabel();
        cmbServico = new javax.swing.JComboBox<>();
        lblData = new javax.swing.JLabel();
        lblHora = new javax.swing.JLabel();
        lblValor = new javax.swing.JLabel();
        txtValor = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblDescricao = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescricao = new javax.swing.JTextArea();
        btnSalvar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        txtData = new javax.swing.JFormattedTextField();
        txtHora = new javax.swing.JFormattedTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pet Shop - Agendamento");
        setMaximumSize(new java.awt.Dimension(600, 650));
        setMinimumSize(new java.awt.Dimension(600, 650));
        setPreferredSize(new java.awt.Dimension(600, 650));
        setResizable(false);
        setSize(new java.awt.Dimension(600, 650));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 26)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(30, 120, 80));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("PET SHOP");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 20, 300, 40));

        lblSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(80, 80, 80));
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("Agendamento");
        getContentPane().add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 300, 25));

        lblDadosAngendamento.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblDadosAngendamento.setForeground(new java.awt.Color(30, 120, 80));
        lblDadosAngendamento.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblDadosAngendamento.setText("DADOS DO AGENDAMENTO");
        getContentPane().add(lblDadosAngendamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 105, 250, 25));

        lblPet.setBackground(new java.awt.Color(51, 51, 51));
        lblPet.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblPet.setText("Pet:");
        getContentPane().add(lblPet, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 135, 30, 20));

        txtPet.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtPet.addActionListener(this::txtPetActionPerformed);
        getContentPane().add(txtPet, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 155, 450, 30));

        lblServico.setBackground(new java.awt.Color(51, 51, 51));
        lblServico.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblServico.setText("Serviço:");
        getContentPane().add(lblServico, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 205, 60, 20));

        cmbServico.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        cmbServico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbServico.addActionListener(this::cmbServicoActionPerformed);
        getContentPane().add(cmbServico, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 225, 450, 30));

        lblData.setBackground(new java.awt.Color(51, 51, 51));
        lblData.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblData.setText("Data:");
        getContentPane().add(lblData, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 275, 40, 20));

        lblHora.setBackground(new java.awt.Color(51, 51, 51));
        lblHora.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblHora.setText("Hora:");
        getContentPane().add(lblHora, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 275, 40, 20));

        lblValor.setBackground(new java.awt.Color(51, 51, 51));
        lblValor.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblValor.setText("Valor:");
        getContentPane().add(lblValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 345, 40, 20));

        txtValor.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtValor.addActionListener(this::txtValorActionPerformed);
        getContentPane().add(txtValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 365, 215, 30));

        lblStatus.setBackground(new java.awt.Color(51, 51, 51));
        lblStatus.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblStatus.setText("Status:");
        getContentPane().add(lblStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 345, 60, 20));

        cmbStatus.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(cmbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 365, 215, 30));

        lblDescricao.setBackground(new java.awt.Color(51, 51, 51));
        lblDescricao.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblDescricao.setText("Descrição:");
        getContentPane().add(lblDescricao, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 415, 70, 20));

        txtDescricao.setColumns(20);
        txtDescricao.setRows(5);
        jScrollPane1.setViewportView(txtDescricao);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 435, 450, 70));

        btnSalvar.setBackground(new java.awt.Color(30, 120, 80));
        btnSalvar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnSalvar.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvar.setText("SALVAR");
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);
        getContentPane().add(btnSalvar, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 520, 250, 36));

        btnVoltar.setBackground(new java.awt.Color(210, 235, 220));
        btnVoltar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(30, 100, 70));
        btnVoltar.setText("VOLTAR");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);
        getContentPane().add(btnVoltar, new org.netbeans.lib.awtextra.AbsoluteConstraints(405, 520, 120, 36));

        txtData.setText("DD/MM/AAAA");
        txtData.setToolTipText("");
        txtData.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtData.addActionListener(this::txtDataActionPerformed);
        getContentPane().add(txtData, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 295, 215, 30));

        txtHora.setText("HH:MM");
        txtHora.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtHora.addActionListener(this::txtHoraActionPerformed);
        getContentPane().add(txtHora, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 295, 215, 30));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtPetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPetActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPetActionPerformed

    private void txtValorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtValorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtValorActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        if (modoFuncionario) {
            salvarStatusFuncionario();
            return;
        }

        if (agendamento != null && !editando) {

            editando = true;

            cmbServico.setEnabled(true);
            txtData.setEditable(true);
            txtHora.setEditable(true);

            btnSalvar.setText("SALVAR AGENDAMENTO");

            cmbServico.requestFocus();

            return;
        }

        salvarAgendamento();
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void cmbServicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbServicoActionPerformed
        int indice = cmbServico.getSelectedIndex();

        if (indice < 0 || indice >= servicos.size()) {
            return;
        }

        Servico servico = servicos.get(indice);

        txtValor.setText(
                String.format(
                        java.util.Locale.US,
                        "%.2f",
                        servico.getValor()
                )
        );

        txtDescricao.setText(
                servico.getDescricao()
        );    }//GEN-LAST:event_cmbServicoActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        voltar();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void txtDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDataActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDataActionPerformed

    private void txtHoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHoraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHoraActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new frmAgendamento().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> cmbServico;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDadosAngendamento;
    private javax.swing.JLabel lblData;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblHora;
    private javax.swing.JLabel lblPet;
    private javax.swing.JLabel lblServico;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblValor;
    private javax.swing.JFormattedTextField txtData;
    private javax.swing.JTextArea txtDescricao;
    private javax.swing.JFormattedTextField txtHora;
    private javax.swing.JTextField txtPet;
    private javax.swing.JTextField txtValor;
    // End of variables declaration//GEN-END:variables
}
