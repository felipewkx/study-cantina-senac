/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author FELIPEGUSTAVOWALKER
 */
import java.awt.CardLayout;
import java.awt.GridBagLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main {

    public static void main(String[] args) {
        Tema.aplicar();
        javax.swing.SwingUtilities.invokeLater(() -> {
            JFrame janelaUnica = new JFrame("Sistema Cantina - Senac");
            janelaUnica.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janelaUnica.setResizable(false);
            janelaUnica.setSize(Tema.RESOLUCAO_PADRAO);
            janelaUnica.setPreferredSize(Tema.RESOLUCAO_PADRAO);
            janelaUnica.setLocationRelativeTo(null);

            CardLayout cardLayout = new CardLayout();
            JPanel painelCards = new JPanel(cardLayout);

            // Instancia as telas existentes mantendo o design do NetBeans
            TelaInicial telaInicial = new TelaInicial();
            TelaLogin telaLogin = new TelaLogin();
            TelaPrincipal telaPrincipal = new TelaPrincipal(null, null);
            TelaCadastroCliente telaClientes = new TelaCadastroCliente();

            // Adiciona o conteúdo de cada janela no CardLayout (envelopado e centralizado)
            painelCards.add(envelopar(telaInicial.getContentPane()), Navegador.TELA_INICIAL);
            painelCards.add(envelopar(telaLogin.getContentPane()), Navegador.TELA_LOGIN);
            painelCards.add(envelopar(telaPrincipal.getContentPane()), Navegador.TELA_PRINCIPAL);
            painelCards.add(envelopar(telaClientes.getContentPane()), Navegador.TELA_CLIENTES);

            // Conecta a barra de menus do Cadastros ao Navegador
            Navegador.registrar(janelaUnica, painelCards, cardLayout, telaPrincipal.getMenuCadastro());

            janelaUnica.setContentPane(painelCards);
            Navegador.mostrar(Navegador.TELA_INICIAL);
            janelaUnica.setVisible(true);
        });
    }

    private static JPanel envelopar(java.awt.Container conteudo) {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(Tema.FUNDO_TELA);
        wrapper.add(conteudo, new java.awt.GridBagConstraints());
        return wrapper;
    }
}
