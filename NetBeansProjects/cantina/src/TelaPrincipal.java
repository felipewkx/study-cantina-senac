
public class TelaPrincipal extends javax.swing.JFrame {

    private final Usuario usuarioLogado;
    private final TelaLogin telaLogin;

    public TelaPrincipal(Usuario usuario, TelaLogin telaLogin) {
        initComponents();
        this.usuarioLogado = usuario;
        this.telaLogin = telaLogin;

        configurarJanela();
        configurarInformacoesUsuario();
        configurarData();
        configurarAtalhos();
        personalizarDesign();
    }

    private void personalizarDesign() {
        Tema.estilizarBotaoNeutro(botaoVoltar);
    }

    private void configurarJanela() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        // Centraliza os cartões informativos no centro da tela de 1024x700
        java.awt.Container conteudoOriginal = getContentPane();
        javax.swing.JPanel painelCentralizador = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painelCentralizador.setBackground(Tema.FUNDO_TELA);
        painelCentralizador.add(conteudoOriginal, new java.awt.GridBagConstraints());
        setContentPane(painelCentralizador);

        setResizable(false);
        setSize(Tema.RESOLUCAO_PADRAO);
        setPreferredSize(Tema.RESOLUCAO_PADRAO);
        setLocationRelativeTo(null);
    }

    private void configurarInformacoesUsuario() {
        if (usuarioLogado != null) {
            rotuloBemVindo.setText("Bem-vindo, " + usuarioLogado.getNome());
        } else {
            rotuloBemVindo.setText("Bem-vindo");
        }
    }

    private void configurarData() {
        java.time.LocalDate hoje = java.time.LocalDate.now();
        java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        rotuloData.setText("Hoje é " + hoje.format(formato));
    }

    private void configurarAtalhos() {
        javax.swing.KeyStroke atalho = javax.swing.KeyStroke.getKeyStroke(
                java.awt.event.KeyEvent.VK_L,
                java.awt.event.InputEvent.CTRL_DOWN_MASK
        );
        getRootPane().getInputMap(
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW
        ).put(atalho, "abrirClientes");
        getRootPane().getActionMap().put(
                "abrirClientes",
                new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                abrirCadastroCliente();
            }
        });

        javax.swing.KeyStroke atalhoSair = javax.swing.KeyStroke.getKeyStroke(
                java.awt.event.KeyEvent.VK_Z,
                java.awt.event.InputEvent.CTRL_DOWN_MASK
        );
        getRootPane().getInputMap(
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW
        ).put(atalhoSair, "sairSistema");
        getRootPane().getActionMap().put(
                "sairSistema",
                new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sairSistema();
            }
        });
    }

    private void abrirCadastroCliente() {
        Navegador.mostrar(Navegador.TELA_CLIENTES);
    }

    private void sairSistema() {
        System.exit(0);
    }

    @Override
    public void dispose() {
        super.dispose();
        if (telaLogin != null && telaLogin.isDisplayable()) {
            java.awt.EventQueue.invokeLater(() -> {
                telaLogin.setVisible(true);
                telaLogin.toFront();
                telaLogin.requestFocus();
            });
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rotuloBemVindo = new javax.swing.JLabel();
        rotuloOrientacao = new javax.swing.JLabel();
        botaoVoltar = new javax.swing.JButton();
        rotuloData = new javax.swing.JLabel();
        menuCadastro = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        itemClientes = new javax.swing.JMenuItem();
        jMenuSair = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        rotuloBemVindo.setFont(new java.awt.Font("Yu Gothic UI", 0, 24)); // NOI18N
        rotuloBemVindo.setText("| Bem-vindo |");

        rotuloOrientacao.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloOrientacao.setText("Escolha uma opção no botão 'Cadastros' do topo.");

        botaoVoltar.setText("Voltar");
        botaoVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoVoltarActionPerformed(evt);
            }
        });

        rotuloData.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloData.setText("Hoje é 00/00/0000");

        jMenu1.setText("Cadastros");

        itemClientes.setText("Clientes");
        itemClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemClientesActionPerformed(evt);
            }
        });
        jMenu1.add(itemClientes);

        menuCadastro.add(jMenu1);

        jMenuSair.setText("Sair");
        jMenuSair.addMenuListener(new javax.swing.event.MenuListener() {
            public void menuCanceled(javax.swing.event.MenuEvent evt) {
            }
            public void menuDeselected(javax.swing.event.MenuEvent evt) {
            }
            public void menuSelected(javax.swing.event.MenuEvent evt) {
                jMenuSairMenuSelected(evt);
            }
        });
        menuCadastro.add(jMenuSair);

        setJMenuBar(menuCadastro);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(138, 138, 138)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(rotuloBemVindo)
                    .addComponent(rotuloOrientacao)
                    .addComponent(botaoVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rotuloData))
                .addContainerGap(134, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(rotuloBemVindo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rotuloOrientacao)
                .addGap(52, 52, 52)
                .addComponent(botaoVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                .addComponent(rotuloData)
                .addGap(50, 50, 50))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemClientesActionPerformed(java.awt.event.ActionEvent evt) {
        abrirCadastroCliente();
    }

    private void botaoVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        Navegador.mostrar(Navegador.TELA_INICIAL);
    }

    private void jMenuSairMenuSelected(javax.swing.event.MenuEvent evt) {
        sairSistema();
    }

    public javax.swing.JMenuBar getMenuCadastro() {
        return this.menuCadastro;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoVoltar;
    private javax.swing.JMenuItem itemClientes;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenuSair;
    private javax.swing.JMenuBar menuCadastro;
    private javax.swing.JLabel rotuloBemVindo;
    private javax.swing.JLabel rotuloData;
    private javax.swing.JLabel rotuloOrientacao;
    // End of variables declaration//GEN-END:variables
}
