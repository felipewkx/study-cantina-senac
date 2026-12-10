
public class TelaInicial extends javax.swing.JFrame {

    private static final int INTERVALO_RELOGIO_MS = 1000;

    public TelaInicial() {
        initComponents();
        personalizarDesign();

        Usuario visitante = new Usuario("Visitante", "", "");
        String mensagemBoasVindas = String.format(
                "<html><div style='text-align: center; line-height: 1.5;'>"
                + "Olá, <b>%s</b>.<br>"
                + "<span style='font-size: 16pt; color: #10B981;'>Sistema de Gestão Cantina</span>"
                + "</div></html>",
                visitante.getNome()
        );
        rotuloBemVindo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        rotuloBemVindo.setText(mensagemBoasVindas);
        atualizarRelogio();

        // Centralização absoluta via GridBagLayout preservando proporções
        java.awt.Container conteudoOriginal = getContentPane();
        javax.swing.JPanel painelCentralizador = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painelCentralizador.setBackground(Tema.FUNDO_TELA);
        painelCentralizador.add(conteudoOriginal, new java.awt.GridBagConstraints());
        setContentPane(painelCentralizador);

        // Fixação estrita em 1024x700 e trava de redimensionamento/maximização
        setResizable(false);
        setSize(Tema.RESOLUCAO_PADRAO);
        setPreferredSize(Tema.RESOLUCAO_PADRAO);
        setLocationRelativeTo(null);

        javax.swing.Timer timer = new javax.swing.Timer(INTERVALO_RELOGIO_MS, e -> atualizarRelogio());
        timer.start();
    }

    private void personalizarDesign() {
        Tema.estilizarBotaoPrimario(botaoLogin);
        Tema.estilizarBotaoPerigo(botaoSair);
    }

    private void atualizarRelogio() {
        java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm:ss");
        rotuloRelogio.setText(java.time.LocalDateTime.now().format(formato));
    }

    private void confirmarSaida() {
        int resposta = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente sair do sistema?",
                "Sair",
                javax.swing.JOptionPane.YES_NO_OPTION
        );
        if (resposta == javax.swing.JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        botaoLogin = new javax.swing.JButton();
        rotuloBemVindo = new javax.swing.JLabel();
        rotuloRelogio = new javax.swing.JLabel();
        botaoSair = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        botaoLogin.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        botaoLogin.setText("Login");
        botaoLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoLoginActionPerformed(evt);
            }
        });

        rotuloBemVindo.setFont(new java.awt.Font("Yu Gothic UI", 0, 28)); // NOI18N
        rotuloBemVindo.setText("Bem-vindo ao Sistema da Cantina");

        rotuloRelogio.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloRelogio.setText("00/00/0000 - 00:00:00");

        botaoSair.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        botaoSair.setText("Sair");
        botaoSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoSairActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(rotuloBemVindo)
                    .addComponent(botaoLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botaoSair, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rotuloRelogio))
                .addContainerGap(124, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(rotuloBemVindo)
                .addGap(30, 30, 30)
                .addComponent(botaoLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(botaoSair, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rotuloRelogio)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botaoLoginActionPerformed(java.awt.event.ActionEvent evt) {
        int estadoAtual = this.getExtendedState();
        TelaLogin telaLogin = new TelaLogin();
        telaLogin.setExtendedState(estadoAtual);
        telaLogin.setVisible(true);
        dispose();
    }

    private void formWindowClosing(java.awt.event.WindowEvent evt) {
        confirmarSaida();
    }

    private void botaoSairActionPerformed(java.awt.event.ActionEvent evt) {
        confirmarSaida();
    }

    public static void main(String args[]) {
        Tema.aplicar();
        java.awt.EventQueue.invokeLater(() -> {
            new TelaInicial().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoLogin;
    private javax.swing.JButton botaoSair;
    private javax.swing.JLabel rotuloBemVindo;
    private javax.swing.JLabel rotuloRelogio;
    // End of variables declaration//GEN-END:variables
}
