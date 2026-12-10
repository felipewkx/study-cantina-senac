
import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.*;

public class Tema {

    // =========================================================================
    // PALETA PRINCIPAL — DARK THEME CANTINA / BISTRÔ (ALTO CONTRASTE)
    // =========================================================================
    public static final Color FUNDO = new Color(0x0F1216);             // Carvão escuro (fundo principal)
    public static final Color SUPERFICIE = new Color(0x181D24);        // Grafite escuro (campos, cards e diálogos)
    public static final Color SUPERFICIE_ALTA = new Color(0x222A34);   // Ardósia elevada (cabeçalhos e áreas ativas)
    public static final Color FUNDO_TABELA = new Color(0x13181E);      // Linha alternada de tabela / comanda

    public static final Color TEXTO = new Color(0xF8FAFC);             // Branco suave nítido (leitura principal)
    public static final Color TEXTO_SECUNDARIO = new Color(0xA8B3C2);  // Cinza-prata legível (legendas e rótulos)
    public static final Color TEXTO_SOB_BOTAO = Color.WHITE;           // Branco puro em todos os botões

    // SELEÇÃO DE ALTO CONTRASTE (CAMPOS, COMBOBOX E TABELAS)
    public static final Color SELECAO_FUNDO = new Color(0x1E6B47);     // Verde-esmeralda escuro forte para seleção
    public static final Color SELECAO_TEXTO = Color.WHITE;           // Texto branco nítido sobre seleção
    public static final Color SELECAO_HOVER = new Color(0x278358);     // Hover na lista suspensa / seleção ativa

    // ACENTO PRINCIPAL — BRONZE / ÂMBAR QUENTE
    public static final Color ACENTO = new Color(0xD9822B);
    public static final Color ACENTO_BRILHO = new Color(0xF3A84B);
    public static final Color ACENTO_ESCURO = new Color(0x8C4D10);
    public static final Color SELECAO_SUAVE = SELECAO_FUNDO;

    // VERDE ESMERALDA ESCURO — CONFIRMAÇÃO / PEDIDO / SALVAR
    public static final Color DESTAQUE = new Color(0x195E3E);
    public static final Color DESTAQUE_TOPO = new Color(0x268257);
    public static final Color DESTAQUE_BASE = new Color(0x103E29);
    public static final Color HOVER_TOPO = new Color(0x2F9C69);
    public static final Color HOVER_BASE = new Color(0x154F34);

    // TERRACOTA / VERMELHO ESCURO — AÇÕES DESTRUTIVAS ("NÃO" / EXCLUIR)
    public static final Color VERMELHO_TOPO = new Color(0xC83E3B);
    public static final Color VERMELHO_BASE = new Color(0x7A1C1D);
    public static final Color VERMELHO_HOVER_TOPO = new Color(0xE04B48);
    public static final Color VERMELHO_HOVER_BASE = new Color(0x942426);

    // ARDÓSIA / AVELÃ ESCURO — AÇÕES SECUNDÁRIAS ("CANCELAR")
    public static final Color CANCELAR_TOPO = new Color(0x495565);
    public static final Color CANCELAR_BASE = new Color(0x2B333E);

    // BORDAS E FOCO
    public static final Color BORDA = new Color(0x323E4D);
    public static final Color BORDA_FOCO = new Color(0xF3A84B);

    // ALIASES DE COMPATIBILIDADE
    public static final Color FUNDO_BRANCO = SUPERFICIE;
    public static final Color AZUL_PRINCIPAL = SUPERFICIE_ALTA;
    public static final Color AZUL_SECUNDARIO = CANCELAR_TOPO;
    public static final Color AZUL_DESTAQUE = SELECAO_FUNDO;
    public static final Color AZUL_BRILHO = ACENTO_BRILHO;
    public static final Color AZUL_CLARO = SELECAO_FUNDO;

    static Color FUNDO_TELA = FUNDO;

    // =========================================================================
    // HIERARQUIA TIPOGRÁFICA
    // =========================================================================
    public static final Font FONTE_TITULO = new Font("Serif", Font.BOLD, 21);
    public static final Font FONTE_SUBTITULO = new Font("SansSerif", Font.BOLD, 16);
    public static final Font FONTE_NORMAL = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONTE_NEGRITO = new Font("SansSerif", Font.BOLD, 14);
    public static final Font FONTE_PEQUENA = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font FONTE_MONO = new Font("Monospaced", Font.BOLD, 13);

    public static void aplicar() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Nao foi possivel aplicar o tema Nimbus.");
        }

        // CONFIGURAÇÕES GERAIS DO NIMBUS
        UIManager.put("control", FUNDO);
        UIManager.put("info", SUPERFICIE);
        UIManager.put("nimbusBase", SUPERFICIE_ALTA);
        UIManager.put("nimbusBlueGrey", BORDA);
        UIManager.put("nimbusLightBackground", SUPERFICIE);
        UIManager.put("text", TEXTO);
        UIManager.put("nimbusFocus", BORDA_FOCO);
        UIManager.put("nimbusSelectionBackground", SELECAO_FUNDO);
        UIManager.put("nimbusSelectedText", SELECAO_TEXTO);

        // PAINÉIS E RÓTULOS
        UIManager.put("Panel.background", FUNDO);
        UIManager.put("Label.foreground", TEXTO);
        UIManager.put("TitledBorder.titleColor", ACENTO_BRILHO);
        UIManager.put("TitledBorder.border", BorderFactory.createLineBorder(BORDA, 1));

        // JANELAS DE AVISO (JOptionPane)
        UIManager.put("OptionPane.background", SUPERFICIE);
        UIManager.put("OptionPane.messageAreaBackground", SUPERFICIE);
        UIManager.put("OptionPane.buttonAreaBackground", SUPERFICIE);
        UIManager.put("OptionPane.foreground", TEXTO);
        UIManager.put("OptionPane.messageForeground", TEXTO);
        UIManager.put("OptionPane.border",
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDA, 1),
                        BorderFactory.createEmptyBorder(14, 16, 14, 16)
                )
        );

        // BOTÕES PRINCIPAIS (DEGRADÊ VERDE-ESMERALDA ESCURO + TEXTO BRANCO)
        UIManager.put("Button.foreground", TEXTO_SOB_BOTAO);
        UIManager.put("Button.background", DESTAQUE);
        UIManager.put("Button.contentMargins", new Insets(10, 22, 10, 22));
        UIManager.put("Button.border", BorderFactory.createEmptyBorder(10, 20, 10, 20));

        Painter<JComponent> painterVerdeNormal = criarDegradeBotao(DESTAQUE_TOPO, DESTAQUE_BASE);
        Painter<JComponent> painterVerdeHover = criarDegradeBotao(HOVER_TOPO, HOVER_BASE);
        Painter<JComponent> painterVerdePressed = criarDegradeBotao(DESTAQUE_BASE, new Color(0x092418));

        UIManager.put("Button[Enabled].backgroundPainter", painterVerdeNormal);
        UIManager.put("Button[Focused].backgroundPainter", painterVerdeNormal);
        UIManager.put("Button[Default].backgroundPainter", painterVerdeNormal);
        UIManager.put("Button[Default+Focused].backgroundPainter", painterVerdeNormal);
        UIManager.put("Button[MouseOver].backgroundPainter", painterVerdeHover);
        UIManager.put("Button[Focused+MouseOver].backgroundPainter", painterVerdeHover);
        UIManager.put("Button[Default+MouseOver].backgroundPainter", painterVerdeHover);
        UIManager.put("Button[Pressed].backgroundPainter", painterVerdePressed);
        UIManager.put("Button[Default+Pressed].backgroundPainter", painterVerdePressed);
        UIManager.put("Button[Disabled].backgroundPainter",
                criarDegradeBotao(new Color(0x3B4956), new Color(0x28323B)));

        // CAMPOS DE TEXTO E SENHA
        UIManager.put("TextField.background", SUPERFICIE);
        UIManager.put("TextField.foreground", TEXTO);
        UIManager.put("TextField.caretForeground", ACENTO_BRILHO);
        UIManager.put("TextField.selectionBackground", SELECAO_FUNDO);
        UIManager.put("TextField.selectionForeground", SELECAO_TEXTO);
        UIManager.put("TextField.contentMargins", new Insets(9, 12, 9, 12));
        UIManager.put("TextField.border",
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDA, 1),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                )
        );

        UIManager.put("PasswordField.background", SUPERFICIE);
        UIManager.put("PasswordField.foreground", TEXTO);
        UIManager.put("PasswordField.caretForeground", ACENTO_BRILHO);
        UIManager.put("PasswordField.selectionBackground", SELECAO_FUNDO);
        UIManager.put("PasswordField.selectionForeground", SELECAO_TEXTO);
        UIManager.put("PasswordField.contentMargins", new Insets(9, 12, 9, 12));
        UIManager.put("PasswordField.border",
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDA, 1),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                )
        );

        UIManager.put("TextArea.background", SUPERFICIE);
        UIManager.put("TextArea.foreground", TEXTO);
        UIManager.put("TextArea.caretForeground", ACENTO_BRILHO);
        UIManager.put("TextArea.selectionBackground", SELECAO_FUNDO);
        UIManager.put("TextArea.selectionForeground", SELECAO_TEXTO);

        // TABELAS
        UIManager.put("Table.background", SUPERFICIE);
        UIManager.put("Table.foreground", TEXTO);
        UIManager.put("Table.alternateRowColor", FUNDO_TABELA);
        UIManager.put("Table.showGrid", true);
        UIManager.put("Table.gridColor", BORDA);
        UIManager.put("Table.selectionBackground", SELECAO_FUNDO);
        UIManager.put("Table.selectionForeground", SELECAO_TEXTO);
        UIManager.put("Table.rowHeight", 36);
        UIManager.put("Table.focusCellHighlightBorder",
                BorderFactory.createLineBorder(BORDA_FOCO, 2));

        // CABEÇALHO DAS TABELAS COM DEGRADÊ
        UIManager.put("TableHeader.background", SUPERFICIE_ALTA);
        UIManager.put("TableHeader.foreground", TEXTO);
        UIManager.put("TableHeader.font", FONTE_NEGRITO);
        UIManager.put("TableHeader.backgroundPainter",
                criarDegradeCabecalho(SUPERFICIE_ALTA, SUPERFICIE));
        UIManager.put("TableHeader.cellBorder",
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 2, 1, ACENTO),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                )
        );

        // COMBOBOX E LISTAS DE SELEÇÃO
        UIManager.put("ComboBox.background", SUPERFICIE);
        UIManager.put("ComboBox.foreground", TEXTO);
        UIManager.put("ComboBox.selectionBackground", SELECAO_FUNDO);
        UIManager.put("ComboBox.selectionForeground", SELECAO_TEXTO);
        UIManager.put("ComboBox.buttonBackground", SUPERFICIE_ALTA);
        UIManager.put("List.background", SUPERFICIE);
        UIManager.put("List.foreground", TEXTO);
        UIManager.put("List.selectionBackground", SELECAO_FUNDO);
        UIManager.put("List.selectionForeground", SELECAO_TEXTO);

        // CHECKBOX, RADIOBUTTON E SCROLLBAR
        UIManager.put("CheckBox.foreground", TEXTO);
        UIManager.put("CheckBox.background", FUNDO);
        UIManager.put("RadioButton.foreground", TEXTO);
        UIManager.put("RadioButton.background", FUNDO);

        UIManager.put("ScrollBar.background", FUNDO);
        UIManager.put("ScrollBar.thumb", CANCELAR_TOPO);
        UIManager.put("ScrollBar.thumbDarkShadow", FUNDO);
        UIManager.put("ScrollBar.thumbHighlight", ACENTO_BRILHO);
        UIManager.put("ScrollBar.track", FUNDO_TABELA);

        // HIERARQUIA DE FONTES
        UIManager.put("defaultFont", FONTE_NORMAL);
        UIManager.put("Label.font", FONTE_NORMAL);
        UIManager.put("TitledBorder.font", FONTE_SUBTITULO);
        UIManager.put("Button.font", FONTE_NEGRITO);
        UIManager.put("TextField.font", FONTE_NORMAL);
        UIManager.put("PasswordField.font", FONTE_NORMAL);
        UIManager.put("TextArea.font", FONTE_NORMAL);
        UIManager.put("ComboBox.font", FONTE_NORMAL);
        UIManager.put("Table.font", FONTE_NORMAL);
        UIManager.put("CheckBox.font", FONTE_NORMAL);
        UIManager.put("RadioButton.font", FONTE_NORMAL);
        UIManager.put("ToolTip.font", FONTE_PEQUENA);
        UIManager.put("ToolTip.background", SUPERFICIE_ALTA);
        UIManager.put("ToolTip.foreground", TEXTO);
        UIManager.put("OptionPane.messageFont", FONTE_NORMAL);
        UIManager.put("OptionPane.buttonFont", FONTE_NEGRITO);
    }

    // =========================================================================
    // HELPERS VISUAIS PARA HIERARQUIA, CONTRASTE E PAINÉIS EM DEGRADÊ
    // =========================================================================
    public static JLabel criarTitulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(FONTE_TITULO);
        lbl.setForeground(TEXTO);
        return lbl;
    }

    public static JLabel criarSubtitulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(FONTE_SUBTITULO);
        lbl.setForeground(ACENTO_BRILHO);
        return lbl;
    }

    public static JLabel criarLegenda(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(FONTE_PEQUENA);
        lbl.setForeground(TEXTO_SECUNDARIO);
        return lbl;
    }

    public static void aplicarBotaoVerdeEscuro(JButton botao) {
        configurarBotao(
                botao,
                DESTAQUE_TOPO,
                DESTAQUE_BASE,
                HOVER_TOPO,
                HOVER_BASE
        );
    }

    public static <E> JComboBox<E> criarComboBox(E[] itens) {
        JComboBox<E> combo = new JComboBox<>(itens);
        configurarComboBox(combo);
        return combo;
    }

    public static <E> void configurarComboBox(JComboBox<E> combo) {
        combo.setFont(FONTE_NORMAL);
        combo.setBackground(SUPERFICIE);
        combo.setForeground(TEXTO);
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus
            ) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );
                lbl.setFont(FONTE_NORMAL);
                lbl.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
                if (isSelected) {
                    lbl.setBackground(SELECAO_FUNDO);
                    lbl.setForeground(SELECAO_TEXTO);
                } else {
                    lbl.setBackground(index % 2 == 0 ? SUPERFICIE : FUNDO_TABELA);
                    lbl.setForeground(TEXTO);
                }
                return lbl;
            }
        });
    }

    public static JPanel criarPainelDegrade(Color topo, Color base) {
        return new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                try {
                    g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                    g2.setPaint(new GradientPaint(0, 0, topo, 0, getHeight(), base));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                } finally {
                    g2.dispose();
                }
            }
        };
    }

    public static void personalizarAviso(JOptionPane painel) {
        painel.setBackground(SUPERFICIE);
        painel.setForeground(TEXTO);
        painel.setFont(FONTE_NORMAL);
        painel.setOpaque(true);

        SwingUtilities.invokeLater(() -> {
            for (Component c : painel.getComponents()) {
                personalizarComponente(c);
            }
        });
    }

    private static void personalizarComponente(Component c) {
        if (c instanceof JPanel) {
            c.setBackground(SUPERFICIE);
            ((JPanel) c).setOpaque(true);
        }

        if (c instanceof JLabel) {
            c.setForeground(TEXTO);
            c.setBackground(SUPERFICIE);
            if (c.getFont() == null) {
                c.setFont(FONTE_NORMAL);
            }
        }

        if (c instanceof JComboBox<?>) {
            configurarComboBox((JComboBox<?>) c);
        }

        if (c instanceof JButton) {
            JButton b = (JButton) c;
            b.setFont(FONTE_NEGRITO);
            b.setForeground(TEXTO_SOB_BOTAO);
            String t = b.getText();

            if (t != null) {
                t = t.trim().toLowerCase();

                if (t.equals("sim") || t.equals("yes") || t.equals("ok") || t.equals("confirmar")) {
                    configurarBotao(
                            b,
                            DESTAQUE_TOPO,
                            DESTAQUE_BASE,
                            HOVER_TOPO,
                            HOVER_BASE
                    );
                } else if (t.equals("não") || t.equals("nao") || t.equals("no") || t.equals("excluir")) {
                    configurarBotao(
                            b,
                            VERMELHO_TOPO,
                            VERMELHO_BASE,
                            VERMELHO_HOVER_TOPO,
                            VERMELHO_HOVER_BASE
                    );
                } else if (t.equals("cancelar") || t.equals("cancel") || t.equals("fechar")) {
                    configurarBotao(
                            b,
                            CANCELAR_TOPO,
                            CANCELAR_BASE,
                            ACENTO_BRILHO,
                            ACENTO_ESCURO
                    );
                } else {
                    aplicarBotaoVerdeEscuro(b);
                }
            } else {
                aplicarBotaoVerdeEscuro(b);
            }
        }

        if (c instanceof Container) {
            for (Component filho : ((Container) c).getComponents()) {
                personalizarComponente(filho);
            }
        }
    }

    private static void configurarBotao(
            JButton b,
            Color topo,
            Color base,
            Color hoverTopo,
            Color hoverBase
    ) {
        b.setForeground(TEXTO_SOB_BOTAO);
        b.setBackground(base);
        b.setFont(FONTE_NEGRITO);
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        b.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                AbstractButton botao = (AbstractButton) c;
                ButtonModel m = botao.getModel();

                Color ct = m.isRollover() ? hoverTopo : topo;
                Color cb = m.isRollover() ? hoverBase : base;

                if (!botao.isEnabled()) {
                    ct = new Color(0x3B4956);
                    cb = new Color(0x28323B);
                } else if (m.isPressed()) {
                    ct = base;
                    cb = new Color(0x092418);
                }

                int w = c.getWidth();
                int h = c.getHeight();

                Graphics2D g2 = (Graphics2D) g.create();
                try {
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                    g2.setPaint(new GradientPaint(0, 0, ct, 0, h, cb));
                    g2.fillRoundRect(1, 1, Math.max(1, w - 3), Math.max(1, h - 3), 14, 14);

                    g2.setColor(new Color(255, 255, 255, 65));
                    g2.drawRoundRect(1, 1, Math.max(1, w - 3), Math.max(1, h - 3), 14, 14);
                } finally {
                    g2.dispose();
                }

                botao.setForeground(TEXTO_SOB_BOTAO);
                super.paint(g, c);
            }

            @Override
            protected void paintText(Graphics g, AbstractButton b, Rectangle textRect, String text) {
                b.setForeground(TEXTO_SOB_BOTAO);
                Graphics2D g2 = (Graphics2D) g.create();
                try {
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setFont(b.getFont());
                    FontMetrics fm = g2.getFontMetrics();
                    int x = textRect.x;
                    int y = textRect.y + fm.getAscent();

                    g2.setColor(new Color(0, 0, 0, 125));
                    g2.drawString(text, x, y + 1);

                    g2.setColor(TEXTO_SOB_BOTAO);
                    g2.drawString(text, x, y);
                } finally {
                    g2.dispose();
                }
            }
        });
    }

    private static Painter<JComponent> criarDegradeCabecalho(Color topo, Color base) {
        return (g, c, w, h) -> {
            if (w <= 0 || h <= 0) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, topo, 0, h, base));
                g2.fillRect(0, 0, w, h);
            } finally {
                g2.dispose();
            }
        };
    }

    private static Painter<JComponent> criarDegradeBotao(
            Color topo,
            Color base
    ) {
        return (g, c, w, h) -> {
            if (w <= 0 || h <= 0) {
                return;
            }

            if (c instanceof AbstractButton) {
                c.setForeground(TEXTO_SOB_BOTAO);
            }

            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);

                // SOMBRA PROFUNDA
                g2.setColor(new Color(0, 0, 0, 110));
                g2.fillRoundRect(1, 3, w - 3, h - 4, 14, 14);

                // GRADIENTE PRINCIPAL
                g2.setPaint(new GradientPaint(0, 0, topo, 0, h, base));
                g2.fillRoundRect(1, 1, w - 3, h - 4, 14, 14);

                // BRILHO SUPERIOR CONTIDO
                g2.setColor(new Color(255, 255, 255, 24));
                g2.fillRoundRect(3, 2, w - 7, Math.max(2, h / 5), 11, 11);

                // BORDA SUPERIOR
                g2.setColor(new Color(255, 255, 255, 70));
                g2.drawRoundRect(1, 1, w - 3, h - 4, 14, 14);

                // LINHA INFERIOR
                g2.setColor(new Color(0, 0, 0, 80));
                g2.drawLine(10, h - 4, w - 11, h - 4);
            } finally {
                g2.dispose();
            }
        };
    }
}
