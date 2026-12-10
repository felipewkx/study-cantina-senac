
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class TelaCadastroCliente extends javax.swing.JFrame {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private List<Cliente> clientes = new ArrayList<>();
    private DefaultTableModel modeloTabela;
    private Integer idSelecionado = null;
    private boolean atualizandoTabela = false;

    public TelaCadastroCliente() {
        initComponents();
        customizarVisual();
        modeloTabela = (DefaultTableModel) tabelaCliente.getModel();

        // Configurações avançadas da JTable (Padrão de mercado: linha com respiro de 36px)
        tabelaCliente.setRowHeight(36);
        tabelaCliente.getTableHeader().setFont(Tema.FONTE_NEGRITO);
        tabelaCliente.getColumnModel().getColumn(0).setMaxWidth(70);

        // Envelopamento e travamento em 1024x700 com centralização fluida
        java.awt.Container conteudoOriginal = getContentPane();
        javax.swing.JPanel painelCentralizador = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painelCentralizador.setBackground(Tema.FUNDO_TELA);
        painelCentralizador.add(conteudoOriginal, new java.awt.GridBagConstraints());
        setContentPane(painelCentralizador);

        setResizable(false);
        setSize(Tema.RESOLUCAO_PADRAO);
        setPreferredSize(Tema.RESOLUCAO_PADRAO);
        setLocationRelativeTo(null);

        // Habilita a ordenação ao clicar no cabeçalho (Crescente / Decrescente)
        javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorter
                = new javax.swing.table.TableRowSorter<>(modeloTabela);
        // Garante que a coluna 0 (ID) ordene como número inteiro (1, 2, 10...) e não texto ("1", "10", "2")
        sorter.setComparator(0, (o1, o2) -> Integer.compare((Integer) o1, (Integer) o2));
        tabelaCliente.setRowSorter(sorter);

        // Tooltip com o caminho do arquivo CSV (Extra 9.1)
        configurarDicaArquivoCsv();

        // Duplo clique na tabela para focar no campo Nome (Extra 8.1)
        configurarDuploCliqueTabela();

        // Tecla DELETE para remover cliente (Extra 8.2)
        configurarTeclaDeleteTabela();

        configurarSelecaoTabela();
        configurarEdicaoTabela();

        campoTelefone.addActionListener(e -> salvarOuEditarCliente());

        // Carrega do arquivo CSV clientes.csv (Aula 9 e 10)
        carregarClientesDoArquivo();
    }

    private void customizarVisual() {
        Tema.estilizarBotaoPrimario(botaoCadastrar);
        Tema.estilizarBotaoNeutro(jButton1); // Botão Editar
        Tema.estilizarBotaoNeutro(botaoLimpar);
        Tema.estilizarBotaoNeutro(botaoVoltar);
        Tema.estilizarBotaoPerigo(botaoRemover);

        Tema.estilizarCampoTexto(campoNome);
        Tema.estilizarCampoTexto(campoEmail);
        Tema.estilizarCampoTexto(campoTelefone);
    }

    /**
     * Extra 9.1: Mostra o caminho absoluto do arquivo CSV como dica.
     */
    private void configurarDicaArquivoCsv() {
        String caminho = clienteDAO.getCaminhoAbsoluto();
        String tooltip = "<html><body style='padding: 4px; font-family: Segoe UI;'>"
                + "<b>Arquivo de Dados:</b> " + caminho
                + "<br><i>Os registros são salvos automaticamente no formato CSV.</i></body></html>";
        tabelaCliente.setToolTipText(tooltip);
        jScrollPane1.setToolTipText(tooltip);
    }

    /**
     * Extra 8.1: Duplo clique na linha seleciona o cliente e leva o foco ao
     * campo Nome.
     */
    private void configurarDuploCliqueTabela() {
        tabelaCliente.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && SwingUtilitiesIsLeftButton(e)) {
                    int linhaView = tabelaCliente.getSelectedRow();
                    if (linhaView >= 0) {
                        preencherCamposComLinhaSelecionada(linhaView);
                        campoNome.requestFocus();
                        campoNome.selectAll();
                    }
                }
            }
        });
    }

    private boolean SwingUtilitiesIsLeftButton(MouseEvent e) {
        return javax.swing.SwingUtilities.isLeftMouseButton(e);
    }

    /**
     * Extra 8.2: Tecla DELETE remove o cliente selecionado.
     */
    private void configurarTeclaDeleteTabela() {
        tabelaCliente.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                    removerCliente();
                }
            }
        });
    }

    private void preencherCamposComLinhaSelecionada(int linhaView) {
        int linhaModel = tabelaCliente.convertRowIndexToModel(linhaView);
        if (linhaModel >= 0 && linhaModel < clientes.size()) {
            Cliente c = clientes.get(linhaModel);
            idSelecionado = c.getId();
            campoNome.setText(c.getNome());
            campoEmail.setText(c.getEmail());
            campoTelefone.setText(c.getTelefone());
            rotuloStatus.setText("Editando: #" + c.getId() + " - " + c.getNome());
        }
    }

    private void configurarSelecaoTabela() {
        tabelaCliente.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !atualizandoTabela) {
                int linhaView = tabelaCliente.getSelectedRow();
                if (linhaView >= 0) {
                    preencherCamposComLinhaSelecionada(linhaView);
                }
            }
        });
    }

    private void configurarEdicaoTabela() {
        modeloTabela.addTableModelListener(e -> {
            if (atualizandoTabela) {
                return;
            }
            int linha = e.getFirstRow();
            int coluna = e.getColumn();
            if (linha < 0 || coluna < 1 || linha >= clientes.size()) {
                return;
            }
            Object valorObj = modeloTabela.getValueAt(linha, coluna);
            String novoValor = valorObj == null ? "" : valorObj.toString().trim();
            Cliente cliente = clientes.get(linha);

            String nomeColuna = switch (coluna) {
                case 1 ->
                    "Nome";
                case 2 ->
                    "E-mail";
                case 3 ->
                    "Telefone";
                default ->
                    "Campo";
            };

            if (novoValor.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "O campo \"" + nomeColuna + "\" não pode ficar em branco.",
                        "Atenção - Campo Obrigatório",
                        JOptionPane.WARNING_MESSAGE
                );
                atualizarTabela();
                return;
            }

            switch (coluna) {
                case 1 ->
                    cliente.setNome(novoValor);
                case 2 ->
                    cliente.setEmail(novoValor);
                case 3 ->
                    cliente.setTelefone(novoValor);
            }

            // Persiste no arquivo CSV (Aula 10)
            clienteDAO.salvarTodos(clientes);

            if (Objects.equals(idSelecionado, cliente.getId())) {
                campoNome.setText(cliente.getNome());
                campoEmail.setText(cliente.getEmail());
                campoTelefone.setText(cliente.getTelefone());
                rotuloStatus.setText("Editando: #" + cliente.getId() + " - " + cliente.getNome());
            }
        });
    }

    private void atualizarTabela() {
        atualizandoTabela = true;
        try {
            // Garante ordenação alfabética (Extra 10.2)
            ClienteDAO.ordenarPorNome(clientes);

            modeloTabela.setRowCount(0);
            for (Cliente cliente : clientes) {
                modeloTabela.addRow(new Object[]{
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getEmail(),
                    cliente.getTelefone()
                });
            }
        } finally {
            atualizandoTabela = false;
        }
        rotuloStatus.setText("Total: " + clientes.size() + " cliente(s) carregado(s).");
        atualizarTitulo();
    }

    private void atualizarTitulo() {
        setTitle("Cadastro de Clientes (" + clientes.size() + " registros)");
    }

    /**
     * Carrega os clientes do arquivo CSV persistido (Aula 9 e 10).
     */
    private void carregarClientesDoArquivo() {
        this.clientes = clienteDAO.listarTodos();
        atualizarTabela();
    }

    private int gerarProximoId() {
        int maiorId = 0;
        for (Cliente c : clientes) {
            if (c.getId() > maiorId) {
                maiorId = c.getId();
            }
        }
        return maiorId + 1;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rotuloNome = new javax.swing.JLabel();
        campoNome = new javax.swing.JTextField();
        rotuloEmail = new javax.swing.JLabel();
        campoEmail = new javax.swing.JTextField();
        rotuloTelefone = new javax.swing.JLabel();
        campoTelefone = new javax.swing.JTextField();
        rotuloTituloCadastro = new javax.swing.JLabel();
        botaoCadastrar = new javax.swing.JButton();
        rotuloStatus = new javax.swing.JLabel();
        botaoVoltar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaCliente = new javax.swing.JTable();
        botaoLimpar = new javax.swing.JButton();
        botaoRemover = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Tela de Cadastro de Cliente");

        rotuloNome.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloNome.setText("Nome:");

        campoNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoNomeActionPerformed(evt);
            }
        });

        rotuloEmail.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloEmail.setText("E-mail:");

        campoEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoEmailActionPerformed(evt);
            }
        });

        rotuloTelefone.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloTelefone.setText("Telefone:");

        campoTelefone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoTelefoneActionPerformed(evt);
            }
        });

        rotuloTituloCadastro.setFont(new java.awt.Font("Yu Gothic UI", 0, 30)); // NOI18N
        rotuloTituloCadastro.setText("Cadastro de Cliente");

        botaoCadastrar.setText("Cadastrar");
        botaoCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoCadastrarActionPerformed(evt);
            }
        });

        rotuloStatus.setFont(new java.awt.Font("Yu Gothic UI", 0, 18)); // NOI18N
        rotuloStatus.setText("Preencha os dados e clique em Cadastrar:");

        botaoVoltar.setText("Voltar");
        botaoVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoVoltarActionPerformed(evt);
            }
        });

        tabelaCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "E-mail", "Telefone"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabelaCliente);

        botaoLimpar.setText("Limpar/Novo");
        botaoLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoLimparActionPerformed(evt);
            }
        });

        botaoRemover.setText("Remover");
        botaoRemover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoRemoverActionPerformed(evt);
            }
        });

        jButton1.setText("Editar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(rotuloTituloCadastro)
                    .addComponent(rotuloStatus)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botaoCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(botaoLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(rotuloNome)
                            .addComponent(rotuloTelefone)
                            .addComponent(rotuloEmail))
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(campoNome, javax.swing.GroupLayout.DEFAULT_SIZE, 194, Short.MAX_VALUE)
                            .addComponent(campoEmail)
                            .addComponent(campoTelefone)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(botaoVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(134, 134, 134)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(130, 130, 130)
                        .addComponent(botaoRemover, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(76, 76, 76))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(rotuloTituloCadastro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(rotuloStatus)
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rotuloNome)
                            .addComponent(campoNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rotuloEmail)
                            .addComponent(campoEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rotuloTelefone)
                            .addComponent(campoTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(botaoCadastrar, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                            .addComponent(botaoLimpar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(34, 34, 34)
                        .addComponent(botaoVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(botaoRemover, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(64, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void campoNomeActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void campoEmailActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void campoTelefoneActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void botaoCadastrarActionPerformed(java.awt.event.ActionEvent evt) {
        adicionarCliente();
    }

    private void botaoVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        Navegador.mostrar(Navegador.TELA_PRINCIPAL);
    }

    private void botaoLimparActionPerformed(java.awt.event.ActionEvent evt) {
        limparCampos();
    }

    private void botaoRemoverActionPerformed(java.awt.event.ActionEvent evt) {
        removerCliente();
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        salvarOuEditarCliente();
    }

    private void removerCliente() {
        if (idSelecionado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um cliente na tabela para remover.",
                    "Nenhum Cliente Selecionado",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Cliente clienteParaRemover = null;
        for (Cliente cliente : clientes) {
            if (Objects.equals(cliente.getId(), idSelecionado)) {
                clienteParaRemover = cliente;
                break;
            }
        }

        if (clienteParaRemover == null) {
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja remover o cliente \"" + clienteParaRemover.getNome() + "\"?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        String nomeRemovido = clienteParaRemover.getNome();
        clientes.remove(clienteParaRemover);

        // Persistência no CSV com substituição segura (Aula 10)
        clienteDAO.salvarTodos(clientes);

        atualizarTabela();
        JOptionPane.showMessageDialog(
                this,
                "Cliente \"" + nomeRemovido + "\" removido com sucesso.",
                "Registro Excluído",
                JOptionPane.INFORMATION_MESSAGE
        );
        limparCampos();
    }

    private String validarCamposObrigatorios(String nome, String email, String telefone) {
        List<String> camposFaltando = new ArrayList<>();
        if (nome.isEmpty()) {
            camposFaltando.add("Nome");
        }
        if (email.isEmpty()) {
            camposFaltando.add("E-mail");
        }
        if (telefone.isEmpty()) {
            camposFaltando.add("Telefone");
        }

        if (camposFaltando.isEmpty()) {
            return null;
        }
        return "Preencha obrigatoriamente os seguintes campos: " + String.join(", ", camposFaltando) + ".";
    }

    private void salvarOuEditarCliente() {
        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String telefone = campoTelefone.getText().trim();

        String mensagemErro = validarCamposObrigatorios(nome, email, telefone);
        if (mensagemErro != null) {
            JOptionPane.showMessageDialog(
                    this,
                    mensagemErro,
                    "Validação de Dados",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (idSelecionado == null) {
            adicionarCliente();
            return;
        }

        boolean encontrado = false;
        for (Cliente cliente : clientes) {
            if (Objects.equals(cliente.getId(), idSelecionado)) {
                cliente.setNome(nome);
                cliente.setEmail(email);
                cliente.setTelefone(telefone);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(
                    this,
                    "O cliente selecionado não foi localizado na lista.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            limparCampos();
            return;
        }

        // Persiste alteração no CSV (Aula 10)
        clienteDAO.salvarTodos(clientes);
        atualizarTabela();

        JOptionPane.showMessageDialog(
                this,
                "Dados de \"" + nome + "\" atualizados com sucesso!",
                "Cadastro Atualizado",
                JOptionPane.INFORMATION_MESSAGE
        );
        limparCampos();
    }

    private void adicionarCliente() {
        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String telefone = campoTelefone.getText().trim();

        String mensagemErro = validarCamposObrigatorios(nome, email, telefone);
        if (mensagemErro != null) {
            JOptionPane.showMessageDialog(
                    this,
                    mensagemErro,
                    "Validação de Dados",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Cliente novoCliente = new Cliente(
                gerarProximoId(),
                nome,
                email,
                telefone
        );

        clientes.add(novoCliente);

        // Salva imediatamente no CSV (Aula 9 e 10)
        clienteDAO.salvarTodos(clientes);

        atualizarTabela();
        JOptionPane.showMessageDialog(
                this,
                "Cliente \"" + novoCliente.getNome() + "\" cadastrado com sucesso!",
                "Cadastro Realizado",
                JOptionPane.INFORMATION_MESSAGE
        );
        limparCampos();
    }

    private void limparCampos() {
        idSelecionado = null;
        tabelaCliente.clearSelection();
        campoNome.setText("");
        campoEmail.setText("");
        campoTelefone.setText("");
        rotuloStatus.setText("Total: " + clientes.size() + " cliente(s) cadastrado(s).");
        atualizarTitulo();
        campoNome.requestFocus();
    }

    public static void main(String args[]) {
        Tema.aplicar();
        java.awt.EventQueue.invokeLater(() -> {
            new TelaCadastroCliente().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoCadastrar;
    private javax.swing.JButton botaoLimpar;
    private javax.swing.JButton botaoRemover;
    private javax.swing.JButton botaoVoltar;
    private javax.swing.JTextField campoEmail;
    private javax.swing.JTextField campoNome;
    private javax.swing.JTextField campoTelefone;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel rotuloEmail;
    private javax.swing.JLabel rotuloNome;
    private javax.swing.JLabel rotuloStatus;
    private javax.swing.JLabel rotuloTelefone;
    private javax.swing.JLabel rotuloTituloCadastro;
    private javax.swing.JTable tabelaCliente;
    // End of variables declaration//GEN-END:variables
}
