
import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;

// Janela fixada em 1024 × 700 px pois é o padrão atual de mercado para ser a resolução da janela
public class Tema {

    public static final Color FUNDO = new Color(0x0C1014);
    public static final Color SUPERFICIE = new Color(0x151B23);
    public static final Color SUPERFICIE_ALTA = new Color(0x212833);
    public static final Color FUNDO_TABELA = new Color(0x10151B);
    public static final Color TEXTO = new Color(0xF3F6FB);
    public static final Color TEXTO_SECUNDARIO = new Color(0x94A3B8);
    public static final Color TEXTO_SOB_BOTAO = Color.WHITE;

    public static final Color VERDE_DESTAQUE = new Color(0x10B981);
    public static final Color VERDE_TOPO = new Color(0x059669);
    public static final Color VERDE_BASE = new Color(0x047857);
    public static final Color VERDE_HOVER_TOPO = new Color(0x10B981);
    public static final Color VERDE_HOVER_BASE = new Color(0x059669);

    public static final Color ACENTO = new Color(0xF59E0B);
    public static final Color ACENTO_BRILHO = new Color(0xFBBF24);

    public static final Color BORDA = new Color(0x2D3748);
    public static final Color BORDA_FOCO = new Color(0x10B981);

    public static final Color VERMELHO_TOPO = new Color(0xEF4444);
    public static final Color VERMELHO_BASE = new Color(0xB91C1C);
    public static final Color VERMELHO_HOVER_TOPO = new Color(0xF87171);
    public static final Color VERMELHO_HOVER_BASE = new Color(0xDC2626);

    public static final Color CINZA_TOPO = new Color(0x475569);
    public static final Color CINZA_BASE = new Color(0x334155);
    public static final Color CINZA_HOVER_TOPO = new Color(0x64748B);
    public static final Color CINZA_HOVER_BASE = new Color(0x475569);

    public static Color FUNDO_TELA = FUNDO;

    // Resolução Padrão Corporativa Fixa de Mercado (Desktop HD 1024x700)
    public static final Dimension RESOLUCAO_PADRAO = new Dimension(1024, 700);

    // Tipografia otimizada para 1024x700 (Escala Modular Harmônica)
    public static final Font FONTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONTE_SUBTITULO = new Font("Segoe UI Semibold", Font.PLAIN, 16);
    public static final Font FONTE_NORMAL = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font FONTE_NEGRITO = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONTE_PEQUENA = new Font("Segoe UI", Font.PLAIN, 13);

    public static void aplicar() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Nimbus Look and Feel não pôde ser carregado.");
        }

        UIManager.put("control", FUNDO);
        UIManager.put("info", SUPERFICIE);
        UIManager.put("nimbusBase", SUPERFICIE_ALTA);
        UIManager.put("nimbusBlueGrey", BORDA);
        UIManager.put("nimbusLightBackground", SUPERFICIE);
        UIManager.put("text", TEXTO);
        UIManager.put("nimbusFocus", BORDA_FOCO);
        UIManager.put("nimbusSelectionBackground", VERDE_BASE);
        UIManager.put("nimbusSelectedText", TEXTO_SOB_BOTAO);

        UIManager.put("Panel.background", FUNDO);
        UIManager.put("Label.foreground", TEXTO);
        UIManager.put("Label.font", FONTE_NORMAL);

        UIManager.put("TextField.background", SUPERFICIE);
        UIManager.put("TextField.foreground", TEXTO);
        UIManager.put("TextField.caretForeground", VERDE_DESTAQUE);
        UIManager.put("TextField.selectionBackground", VERDE_BASE);
        UIManager.put("TextField.selectionForeground", TEXTO_SOB_BOTAO);
        UIManager.put("TextField.font", FONTE_NORMAL);

        UIManager.put("PasswordField.background", SUPERFICIE);
        UIManager.put("PasswordField.foreground", TEXTO);
        UIManager.put("PasswordField.caretForeground", VERDE_DESTAQUE);
        UIManager.put("PasswordField.selectionBackground", VERDE_BASE);
        UIManager.put("PasswordField.selectionForeground", TEXTO_SOB_BOTAO);
        UIManager.put("PasswordField.font", FONTE_NORMAL);

        UIManager.put("Table.background", SUPERFICIE);
        UIManager.put("Table.foreground", TEXTO);
        UIManager.put("Table.alternateRowColor", FUNDO_TABELA);
        UIManager.put("Table.selectionBackground", VERDE_BASE);
        UIManager.put("Table.selectionForeground", TEXTO_SOB_BOTAO);
        UIManager.put("Table.gridColor", BORDA);
        UIManager.put("Table.font", FONTE_NORMAL);

        UIManager.put("TableHeader.background", SUPERFICIE_ALTA);
        UIManager.put("TableHeader.foreground", TEXTO);
        UIManager.put("TableHeader.font", FONTE_NEGRITO);

        UIManager.put("ToolTip.background", SUPERFICIE_ALTA);
        UIManager.put("ToolTip.foreground", TEXTO);
        UIManager.put("ToolTip.border", BorderFactory.createLineBorder(BORDA));
    }

    public static void estilizarBotaoPrimario(JButton botao) {
        configurarEstiloBotao(botao, VERDE_TOPO, VERDE_BASE, VERDE_HOVER_TOPO, VERDE_HOVER_BASE);
    }

    public static void estilizarBotaoPerigo(JButton botao) {
        configurarEstiloBotao(botao, VERMELHO_TOPO, VERMELHO_BASE, VERMELHO_HOVER_TOPO, VERMELHO_HOVER_BASE);
    }

    public static void estilizarBotaoNeutro(JButton botao) {
        configurarEstiloBotao(botao, CINZA_TOPO, CINZA_BASE, CINZA_HOVER_TOPO, CINZA_HOVER_BASE);
    }

    public static void estilizarCampoTexto(JTextField campo) {
        campo.setBackground(SUPERFICIE);
        campo.setForeground(TEXTO);
        campo.setCaretColor(VERDE_DESTAQUE);
        Border bordaNormal = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA, 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        );
        Border bordaFoco = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA_FOCO, 2, true),
                BorderFactory.createEmptyBorder(5, 9, 5, 9)
        );
        campo.setBorder(bordaNormal);
        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                campo.setBorder(bordaFoco);
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                campo.setBorder(bordaNormal);
            }
        });
    }

    private static void configurarEstiloBotao(JButton b, Color topo, Color base, Color hoverTopo, Color hoverBase) {
        b.setFont(FONTE_NEGRITO);
        b.setForeground(TEXTO_SOB_BOTAO);
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Garante que o botão tenha margem interna e nunca fique minúsculo
        b.setMargin(new Insets(8, 20, 8, 20));

        Dimension pref = b.getPreferredSize();
        int largura = Math.max(pref.width, 110);
        int altura = Math.max(pref.height, 38);
        b.setPreferredSize(new Dimension(largura, altura));

        b.setUI(new BasicButtonUI() {
            @Override
            public Dimension getPreferredSize(JComponent c) {
                Dimension d = super.getPreferredSize(c);
                if (d != null) {
                    d.width = Math.max(d.width + 32, 110);
                    d.height = Math.max(d.height + 12, 38);
                }
                return d;
            }

            @Override
            public void paint(Graphics g, JComponent c) {
                AbstractButton btn = (AbstractButton) c;
                ButtonModel m = btn.getModel();
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = c.getWidth();
                int h = c.getHeight();

                Color c1 = m.isRollover() ? hoverTopo : topo;
                Color c2 = m.isRollover() ? hoverBase : base;
                if (m.isPressed()) {
                    c1 = base;
                    c2 = topo;
                }
                if (!btn.isEnabled()) {
                    c1 = new Color(0x334155);
                    c2 = new Color(0x1E293B);
                }

                // Sombra sutil
                g2.setColor(new Color(0, 0, 0, 75));
                g2.fillRoundRect(2, 3, w - 4, h - 3, 12, 12);

                // Gradiente de fundo do botão
                g2.setPaint(new GradientPaint(0, 0, c1, 0, h, c2));
                g2.fillRoundRect(1, 1, w - 2, h - 3, 12, 12);

                // Linha de contorno fina (brilho)
                g2.setColor(new Color(255, 255, 255, 45));
                g2.drawRoundRect(1, 1, w - 3, h - 4, 12, 12);

                g2.dispose();
                super.paint(g, c);
            }
        });
    }
}
