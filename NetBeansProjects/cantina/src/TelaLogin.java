
public class TelaLogin extends javax.swing.JFrame {

    private final Autenticador autenticador = new Autenticador();
    private int tentativaLogin = 0;

    public TelaLogin() {
        initComponents();
        configurarJanela();
        configurarEventos();
        personalizarDesign();
    }

    private void personalizarDesign() {
        Tema.estilizarBotaoPrimario(botaoEntrar);
        Tema.estilizarCampoTexto(campoUsuario);
        campoSenha.setBackground(Tema.SUPERFICIE);
        campoSenha.setForeground(Tema.TEXTO);
        campoSenha.setCaretColor(Tema.VERDE_DESTAQUE);
        campoSenha.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(Tema.BORDA, 1, true),
                javax.swing.BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
    }

    private void configurarJanela() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        java.awt.Container conteudoOriginal = getContentPane();
        java.awt.Dimension tamanhoReal = conteudoOriginal.getPreferredSize();
        conteudoOriginal.setMinimumSize(tamanhoReal);
        conteudoOriginal.setMaximumSize(tamanhoReal);

        javax.swing.JPanel painelCentralizador = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painelCentralizador.setBackground(Tema.FUNDO_TELA);
        painelCentralizador.add(conteudoOriginal, new java.awt.GridBagConstraints());
        setContentPane(painelCentralizador);

        // Fixa a resolução em 1024x700, impede maximização e centraliza
        setResizable(false);
        setSize(Tema.RESOLUCAO_PADRAO);
        setPreferredSize(Tema.RESOLUCAO_PADRAO);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(botaoEntrar);
    }

    private void configurarEventos() {
        campoUsuario.addActionListener(e -> validarLogin());
        campoSenha.addActionListener(e -> validarLogin());
    }

    private void validarLogin() {
        String usuarioDigitado = campoUsuario.getText().trim();
        String senhaDigitada = new String(campoSenha.getPassword()).trim();

        if (usuarioDigitado.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Informe o usuário.",
                    "Atenção",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            campoUsuario.requestFocus();
            return;
        }

        if (senhaDigitada.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Informe a senha.",
                    "Atenção",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            campoSenha.requestFocus();
            return;
        }

        Usuario tentativa = new Usuario(usuarioDigitado, senhaDigitada);
        Usuario logado = autenticador.autenticar(tentativa);

        if (logado != null) {
            // Limpa os campos para o próximo uso e vai para o menu principal
            campoUsuario.setText("");
            campoSenha.setText("");
            Navegador.mostrar(Navegador.TELA_PRINCIPAL);
        } else {
            tentativaLogin++;
            if (tentativaLogin >= 3) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Número máximo de tentativas atingido.\nAguarde 3 segundos para tentar novamente.",
                        "Limite atingido",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
                tentativaLogin = 0;
                campoUsuario.setText("");
                campoSenha.setText("");
                botaoEntrar.setEnabled(false);
                javax.swing.Timer temporizador = new javax.swing.Timer(3000, e -> {
                    botaoEntrar.setEnabled(true);
                    campoUsuario.requestFocus();
                });
                temporizador.setRepeats(false);
                temporizador.start();
            } else {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Usuário ou senha inválidos.\nTentativa " + tentativaLogin + " de 3.",
                        "Erro de autenticação",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
                campoSenha.setText("");
                campoSenha.requestFocus();
            }
        }
    }

    private void alternarVisibilidadeSenha() {
        campoSenha.setEchoChar(caixaMostrarSenha.isSelected() ? (char) 0 : '•');
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rotuloUsuario = new javax.swing.JLabel();
        campoUsuario = new javax.swing.JTextField();
        rotuloSenha = new javax.swing.JLabel();
        campoSenha = new javax.swing.JPasswordField();
        rotuloAcessarConta = new javax.swing.JLabel();
        botaoEntrar = new javax.swing.JButton();
        caixaMostrarSenha = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        rotuloUsuario.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloUsuario.setText("Usuário:");

        campoUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoUsuarioActionPerformed(evt);
            }
        });

        rotuloSenha.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloSenha.setText("Senha:");

        campoSenha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoSenhaActionPerformed(evt);
            }
        });

        rotuloAcessarConta.setFont(new java.awt.Font("Yu Gothic UI", 0, 24)); // NOI18N
        rotuloAcessarConta.setText("ACESSAR CONTA");

        botaoEntrar.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        botaoEntrar.setText("Entrar");
        botaoEntrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoEntrarActionPerformed(evt);
            }
        });

        caixaMostrarSenha.setText("Mostrar senha");
        caixaMostrarSenha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                caixaMostrarSenhaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(rotuloUsuario)
                    .addComponent(rotuloSenha))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rotuloAcessarConta)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(campoUsuario)
                            .addComponent(campoSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(caixaMostrarSenha)))
                .addContainerGap(44, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(botaoEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(200, 200, 200))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(rotuloAcessarConta)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rotuloUsuario)
                    .addComponent(campoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rotuloSenha)
                    .addComponent(campoSenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(caixaMostrarSenha))
                .addGap(32, 32, 32)
                .addComponent(botaoEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(66, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void campoUsuarioActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void campoSenhaActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void botaoEntrarActionPerformed(java.awt.event.ActionEvent evt) {
        validarLogin();
    }

    private void caixaMostrarSenhaActionPerformed(java.awt.event.ActionEvent evt) {
        alternarVisibilidadeSenha();
    }

    public static void main(String args[]) {
        Tema.aplicar();
        java.awt.EventQueue.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoEntrar;
    private javax.swing.JCheckBox caixaMostrarSenha;
    private javax.swing.JPasswordField campoSenha;
    private javax.swing.JTextField campoUsuario;
    private javax.swing.JLabel rotuloAcessarConta;
    private javax.swing.JLabel rotuloSenha;
    private javax.swing.JLabel rotuloUsuario;
    // End of variables declaration//GEN-END:variables
}
