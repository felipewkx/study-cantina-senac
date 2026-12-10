/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author FELIPEGUSTAVOWALKER
 */
public class TelaCadastroCliente extends javax.swing.JFrame {

    private List<Cliente> clientes = new ArrayList<>();
    private int proximoId = 1;
    private DefaultTableModel modeloTabela;
    private Integer idSelecionado = null;
    private boolean atualizandoTabela = false;

    /**
     * Creates new form TelaCadastroCliente
     */
    public TelaCadastroCliente() {
        initComponents();

        modeloTabela = (DefaultTableModel) tabelaCliente.getModel();

        tabelaCliente.setRowHeight(26);

        tabelaCliente.getTableHeader().setFont(
                tabelaCliente.getTableHeader().getFont()
                        .deriveFont(java.awt.Font.BOLD)
        );

        tabelaCliente.getColumnModel().getColumn(0).setMaxWidth(60);

        setLocationRelativeTo(null);
        configurarSelecaoTabela();
        configurarEdicaoTabela();

        // Permite cadastrar ou salvar edição pressionando ENTER no campo telefone
        campoTelefone.addActionListener(e -> salvarOuEditarCliente());

        // Carrega os clientes de teste
        carregarCliente();

        // Atualiza o título e a quantidade de clientes
        atualizarTitulo();
    }

    private void configurarSelecaoTabela() {
        tabelaCliente.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !atualizandoTabela) {
                int linhaView = tabelaCliente.getSelectedRow();
                if (linhaView >= 0) {
                    int linhaModel = tabelaCliente.convertRowIndexToModel(linhaView);
                    if (linhaModel >= 0 && linhaModel < clientes.size()) {
                        Cliente c = clientes.get(linhaModel);
                        idSelecionado = c.getId();
                        campoNome.setText(c.getNome());
                        campoEmail.setText(c.getEmail());
                        campoTelefone.setText(c.getTelefone());
                        rotuloStatus.setText("Editando cliente #" + c.getId() + " (" + c.getNome() + ")");
                    }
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

            if (Objects.equals(idSelecionado, cliente.getId())) {
                campoNome.setText(cliente.getNome());
                campoEmail.setText(cliente.getEmail());
                campoTelefone.setText(cliente.getTelefone());
                rotuloStatus.setText("Editando cliente #" + cliente.getId() + " (" + cliente.getNome() + ")");
            }
        });
    }

    // Atualiza os dados exibidos na JTable
    private void atualizarTabela() {
        atualizandoTabela = true;
        try {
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

        // Atualiza a quantidade de clientes
        rotuloStatus.setText(
                "Total: " + clientes.size() + " Clientes."
        );

        atualizarTitulo();
    }

    // Atualiza o título da janela
    private void atualizarTitulo() {

        setTitle(
                "Cadastro de Clientes - "
                + clientes.size() + " Clientes"
        );
    }

    // Carrega os clientes de teste
    private void carregarCliente() {

        clientes.add(new Cliente(
                proximoId++,
                "Peter Parker",
                "pparker@email.com",
                "51999877765"
        ));

        clientes.add(new Cliente(
                proximoId++,
                "Bruce Wayne",
                "bwayne@email.com",
                "51999877766"
        ));

        // Exibe os clientes na tabela
        atualizarTabela();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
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

    private void campoNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoNomeActionPerformed

    private void campoEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoEmailActionPerformed

    private void campoTelefoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoTelefoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoTelefoneActionPerformed

    private void botaoCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoCadastrarActionPerformed
        adicionarCliente();
    }//GEN-LAST:event_botaoCadastrarActionPerformed

    private void botaoVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_botaoVoltarActionPerformed

    private void botaoLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoLimparActionPerformed
        limparCampos();
    }//GEN-LAST:event_botaoLimparActionPerformed

    private void botaoSalvarEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoSalvarEditarActionPerformed
        salvarOuEditarCliente();
    }//GEN-LAST:event_botaoSalvarEditarActionPerformed

    private void botaoRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoRemoverActionPerformed
        removerCliente();        // TODO add your handling code here:
    }//GEN-LAST:event_botaoRemoverActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        salvarOuEditarCliente();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void removerCliente() {
        // 1. Verifica se algum cliente foi selecionado na tabela
        if (idSelecionado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um cliente na tabela para remover.",
                    "Nenhum Cliente Selecionado",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 2. Busca o cliente pelo ID para exibir o nome na confirmação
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

        // 3. Pede confirmação antes de excluir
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

        // 4. Remove da lista, reorganiza os IDs em sequência, atualiza a tela e limpa os campos
        String nomeRemovido = clienteParaRemover.getNome();
        clientes.remove(clienteParaRemover);

        int novoId = 1;
        for (Cliente cliente : clientes) {
            cliente.setId(novoId++);
        }

        atualizarTabela();

        JOptionPane.showMessageDialog(
                this,
                "Cliente \"" + nomeRemovido + "\" removido com sucesso.",
                "Cadastro Removido",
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
        return "Não é possível salvar com campo(s) em branco. Preencha obrigatoriamente: "
                + String.join(", ", camposFaltando) + ".";
    }

    // Salva edição se houver cliente selecionado, ou cadastra um novo cliente
    private void salvarOuEditarCliente() {
        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String telefone = campoTelefone.getText().trim();

        String mensagemErro = validarCamposObrigatorios(nome, email, telefone);
        if (mensagemErro != null) {
            JOptionPane.showMessageDialog(
                    this,
                    mensagemErro,
                    "Validação de Dados - Campos Obrigatórios",
                    JOptionPane.WARNING_MESSAGE
            );
            if (nome.isEmpty()) {
                campoNome.requestFocus();
            } else if (email.isEmpty()) {
                campoEmail.requestFocus();
            } else {
                campoTelefone.requestFocus();
            }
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
                    "O cliente selecionado não foi encontrado na lista.",
                    "Cliente Não Encontrado",
                    JOptionPane.WARNING_MESSAGE
            );
            limparCampos();
            return;
        }

        atualizarTabela();

        JOptionPane.showMessageDialog(
                this,
                "Dados do cliente \"" + nome + "\" atualizados com sucesso.",
                "Cadastro Atualizado",
                JOptionPane.INFORMATION_MESSAGE
        );

        limparCampos();
    }

    // Método responsável por cadastrar um novo cliente
// Retorna o menor ID inteiro positivo que não está em uso
    private int obterProximoIdDisponivel() {
        int idCandidato = 1;
        while (true) {
            boolean emUso = false;
            for (Cliente c : clientes) {
                if (c.getId() == idCandidato) {
                    emUso = true;
                    break;
                }
            }
            if (!emUso) {
                return idCandidato;
            }
            idCandidato++;
        }
    }

    // Método responsável por cadastrar um novo cliente
    private void adicionarCliente() {

        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String telefone = campoTelefone.getText().trim();

        String mensagemErro = validarCamposObrigatorios(nome, email, telefone);
        if (mensagemErro != null) {
            JOptionPane.showMessageDialog(
                    this,
                    mensagemErro,
                    "Validação de Dados - Campos Obrigatórios",
                    JOptionPane.WARNING_MESSAGE
            );
            if (nome.isEmpty()) {
                campoNome.requestFocus();
            } else if (email.isEmpty()) {
                campoEmail.requestFocus();
            } else {
                campoTelefone.requestFocus();
            }
            return;
        }

        // Cria o novo cliente usando o menor ID livre
        Cliente novoCliente = new Cliente(
                obterProximoIdDisponivel(),
                nome,
                email,
                telefone
        );

        // ADICIONA O CLIENTE NA LISTA
        clientes.add(novoCliente);

        // ATUALIZA A TABELA COM O NOVO CLIENTE
        atualizarTabela();

        // Exibe mensagem de sucesso
        JOptionPane.showMessageDialog(
                this,
                "Cliente \"" + novoCliente.getNome()
                + "\" cadastrado com sucesso.",
                "Cadastro Concluído",
                JOptionPane.INFORMATION_MESSAGE
        );

        // Limpa os campos após cadastrar
        limparCampos();
    }

    // Método responsável por limpar os campos
    private void limparCampos() {

        idSelecionado = null;
        tabelaCliente.clearSelection();
        campoNome.setText("");
        campoEmail.setText("");
        campoTelefone.setText("");

        // Mantém a quantidade atualizada no status
        rotuloStatus.setText(
                "Total: " + clientes.size() + " Clientes."
        );

        // Atualiza o título da janela
        atualizarTitulo();

        // Retorna o cursor para o campo Nome
        campoNome.requestFocus();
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

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new TelaCadastroCliente().setVisible(true);
        });
    }
}
