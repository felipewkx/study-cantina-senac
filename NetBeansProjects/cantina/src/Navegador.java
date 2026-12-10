
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;

public class Navegador {

    private static JFrame janelaPrincipal;
    private static JPanel painelCards;
    private static CardLayout cardLayout;
    private static JMenuBar menuBarSistema;

    public static final String TELA_INICIAL = "INICIAL";
    public static final String TELA_LOGIN = "LOGIN";
    public static final String TELA_PRINCIPAL = "PRINCIPAL";
    public static final String TELA_CLIENTES = "CLIENTES";

    public static void registrar(JFrame frame, JPanel cards, CardLayout layout, JMenuBar menuBar) {
        janelaPrincipal = frame;
        painelCards = cards;
        cardLayout = layout;
        menuBarSistema = menuBar;
    }

    public static void mostrar(String nomeTela) {
        if (cardLayout != null && painelCards != null) {
            cardLayout.show(painelCards, nomeTela);

            // Exibe a barra de menus somente quando o usuário estiver logado
            if (janelaPrincipal != null && menuBarSistema != null) {
                boolean logado = nomeTela.equals(TELA_PRINCIPAL) || nomeTela.equals(TELA_CLIENTES);
                janelaPrincipal.setJMenuBar(logado ? menuBarSistema : null);
                janelaPrincipal.revalidate();
                janelaPrincipal.repaint();
            }
        }
    }

    public static JFrame getJanela() {
        return janelaPrincipal;
    }
}
