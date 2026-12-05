


import dao.ConsultaDAO;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.CadConsulta;
import model.UsuarioModel;




public final class TelaAgendamento extends javax.swing.JFrame {
    
    private final UsuarioModel usuarioLogado;
    private List<CadConsulta> listaConsultas;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaAgendamento.class.getName());


    public TelaAgendamento(UsuarioModel usuario) {
        initComponents();
        setLocationRelativeTo(null);
        this.usuarioLogado = usuario;
        lblUsuarioLogado.setText("Usuário: " + usuario.getNome() + " (" + usuario.getPerfil() + ")");
        configurarPermissoes();
        atualizarTabela();
    }

    private TelaAgendamento() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void configurarPermissoes() {
        String perfil = usuarioLogado.getPerfil();

        if (perfil.equalsIgnoreCase("Administrador")) {
            // Acesso total
            btnPacientes.setEnabled(true);
            btnNutricionistas.setEnabled(true);
            btnNovaConsulta.setEnabled(true);
            btnExcluirConsulta.setEnabled(true);
            btnDetalheConsulta.setEnabled(true);
        } else if (perfil.equalsIgnoreCase("Atendente")) {
            // Sem acesso a DetalheConsulta
            btnPacientes.setEnabled(true);
            btnNutricionistas.setEnabled(true);
            btnNovaConsulta.setEnabled(true);
            btnExcluirConsulta.setEnabled(true);
            btnDetalheConsulta.setEnabled(false);
        } else if (perfil.equalsIgnoreCase("Nutricionista")) {
            // Acesso exclusivo a DetalheConsulta
            btnPacientes.setEnabled(false);
            btnNutricionistas.setEnabled(false);
            btnNovaConsulta.setEnabled(false);
            btnExcluirConsulta.setEnabled(false);
            btnDetalheConsulta.setEnabled(true);
        }
    }

    void atualizarTabela() {
        ConsultaDAO dao = new ConsultaDAO();
        listaConsultas = dao.listarConsultas();
        DefaultTableModel modelo = (DefaultTableModel) tblConsultas.getModel();
        modelo.setRowCount(0);

    // 1. Cria os formatadores para data e hora
    DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        for (CadConsulta c : listaConsultas) {
           // 2. Converte java.sql.Date -> LocalDate e java.sql.Time -> LocalTime antes de formatar
            String dataFormatada = (c.getDataConsulta() != null) 
                    ? c.getDataConsulta().toLocalDate().format(formatoData) 
                    : "";
                    
            String horaFormatada = (c.getHoraConsulta() != null) 
                    ? c.getHoraConsulta().toLocalTime().format(formatoHora) 
                    : "";

        // 3. Passa as Strings formatadas para a tabela
            
            modelo.addRow(new Object[]{
                c.getId(),
                c.getNomePaciente(),
                c.getNomeNutricionista(),
                dataFormatada,
                horaFormatada,
                c.getStatus()
            });
        }
    }  
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblConsultas = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnNovaConsulta = new javax.swing.JButton();
        btnExcluirConsulta = new javax.swing.JButton();
        btnDetalheConsulta = new javax.swing.JButton();
        botaoFinalizarConsulta = new javax.swing.JButton();
        btnPacientes = new javax.swing.JButton();
        btnNutricionistas = new javax.swing.JButton();
        lblUsuarioLogado = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblConsultas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Id", "NomePaciente", "NomeNutricionista", "DataConsulta", "HoraConsulta", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblConsultas);

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel1.setText("Boas vindas ao Sistema de Agendamento");

        btnNovaConsulta.setText("Nova Consulta");
        btnNovaConsulta.addActionListener(this::btnNovaConsultaActionPerformed);

        btnExcluirConsulta.setText("Excluir Consulta");
        btnExcluirConsulta.addActionListener(this::btnExcluirConsultaActionPerformed);

        btnDetalheConsulta.setText("Detalhes da Consulta");
        btnDetalheConsulta.addActionListener(this::btnDetalheConsultaActionPerformed);

        botaoFinalizarConsulta.setText("Sair do Sistema");
        botaoFinalizarConsulta.addActionListener(this::botaoFinalizarConsultaActionPerformed);

        btnPacientes.setText("Cadastro de Pacientes");
        btnPacientes.addActionListener(this::btnPacientesActionPerformed);

        btnNutricionistas.setText("Cadastro de Nutricionistas");
        btnNutricionistas.addActionListener(this::btnNutricionistasActionPerformed);

        lblUsuarioLogado.setText("Usuario");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnPacientes)
                                .addGap(88, 88, 88)
                                .addComponent(btnNutricionistas))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnNovaConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(btnExcluirConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnDetalheConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addComponent(botaoFinalizarConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblUsuarioLogado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblUsuarioLogado)
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNovaConsulta)
                    .addComponent(btnExcluirConsulta)
                    .addComponent(btnDetalheConsulta))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPacientes)
                    .addComponent(btnNutricionistas))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(botaoFinalizarConsulta)
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNovaConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovaConsultaActionPerformed
        new TelaCadastroConsulta(this).setVisible(true);
    }//GEN-LAST:event_btnNovaConsultaActionPerformed

    private void btnExcluirConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirConsultaActionPerformed
        int linha = tblConsultas.getSelectedRow();
        if (linha >= 0) {
            CadConsulta selecionada = listaConsultas.get(linha);
            new ExcluirConsulta(this, selecionada).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Selecione uma consulta na tabela para excluir.");
        }
    }//GEN-LAST:event_btnExcluirConsultaActionPerformed

    private void btnDetalheConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalheConsultaActionPerformed
        int linha = tblConsultas.getSelectedRow();
        if (linha >= 0) {
            CadConsulta selecionada = listaConsultas.get(linha);
            new DetalheConsulta(this, selecionada).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Selecione uma consulta na tabela para ver os detalhes.");
        }
    }//GEN-LAST:event_btnDetalheConsultaActionPerformed

    private void botaoFinalizarConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoFinalizarConsultaActionPerformed
        System.exit(0);
    }//GEN-LAST:event_botaoFinalizarConsultaActionPerformed

    private void btnPacientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPacientesActionPerformed
        new TelaPaciente().setVisible(true);
    }//GEN-LAST:event_btnPacientesActionPerformed

    private void btnNutricionistasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNutricionistasActionPerformed
        new Nutricionista().setVisible(true);        
    }//GEN-LAST:event_btnNutricionistasActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new TelaAgendamento().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoFinalizarConsulta;
    private javax.swing.JButton btnDetalheConsulta;
    private javax.swing.JButton btnExcluirConsulta;
    private javax.swing.JButton btnNovaConsulta;
    private javax.swing.JButton btnNutricionistas;
    private javax.swing.JButton btnPacientes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblUsuarioLogado;
    private javax.swing.JTable tblConsultas;
    // End of variables declaration//GEN-END:variables

    void carregarTabela() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
}
