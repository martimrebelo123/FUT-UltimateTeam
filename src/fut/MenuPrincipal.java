package fut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuPrincipal extends JFrame {

    private Clube clube;
    private Mercado mercado;

    // Cores do tema FIFA
    private static final Color COR_FUNDO = new Color(0, 20, 50);
    private static final Color COR_DOURADO = new Color(200, 155, 60);
    private static final Color COR_AZUL_CLARO = new Color(0, 120, 215);
    private static final Color COR_TEXTO = Color.WHITE;
    private static final Color COR_HOVER = new Color(0, 160, 255);

    public MenuPrincipal(Clube clube, Mercado mercado) {
        this.clube = clube;
        this.mercado = mercado;
        configurarJanela();
        criarInterface();
    }

    private void configurarJanela() {
        setTitle("⚽ FIFA Ultimate Team");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void criarInterface() {
        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(COR_FUNDO);

        // TOPO - Título e info do clube
        JPanel painelTopo = criarPainelTopo();
        painelPrincipal.add(painelTopo, BorderLayout.NORTH);

        // CENTRO - Botões do menu
        JPanel painelCentro = criarPainelCentro();
        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        // RODAPÉ
        JPanel painelRodape = criarPainelRodape();
        painelPrincipal.add(painelRodape, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    private JPanel criarPainelTopo() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(0, 10, 30));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Título
        JLabel lblTitulo = new JLabel("⚽ FIFA ULTIMATE TEAM", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial Black", Font.BOLD, 32));
        lblTitulo.setForeground(COR_DOURADO);

        // Info do clube
        JLabel lblClube = new JLabel("🏆 " + clube.getNome() + "  |  💰 " + clube.getMoedas() + " moedas  |  👥 " + clube.getPlantel().size() + " jogadores", SwingConstants.CENTER);
        lblClube.setFont(new Font("Arial", Font.PLAIN, 14));
        lblClube.setForeground(COR_TEXTO);

        painel.add(lblTitulo, BorderLayout.CENTER);
        painel.add(lblClube, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelCentro() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(COR_FUNDO);
        painel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

        // Linha 1
        gbc.gridx = 0; gbc.gridy = 0;
        painel.add(criarBotaoMenu("👥 VER PLANTEL", "Ver e gerir os teus jogadores", e -> abrirPlantel()), gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        painel.add(criarBotaoMenu("⭐ EQUIPA TITULAR", "Definir os 11 titulares", e -> abrirEquipaTitular()), gbc);

        // Linha 2
        gbc.gridx = 0; gbc.gridy = 1;
        painel.add(criarBotaoMenu("🛒 MERCADO", "Comprar e vender jogadores", e -> abrirMercado()), gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        painel.add(criarBotaoMenu("⚽ SIMULAR JOGO", "Jogar contra outro clube", e -> abrirSimuladorJogo()), gbc);

        // Linha 3
        gbc.gridx = 0; gbc.gridy = 2;
        painel.add(criarBotaoMenu("💾 GUARDAR JOGO", "Guardar o progresso", e -> guardarJogo()), gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        painel.add(criarBotaoMenu("🚪 SAIR", "Fechar o jogo", e -> sair()), gbc);

        return painel;
    }

    private JButton criarBotaoMenu(String texto, String descricao, ActionListener acao) {
        JButton btn = new JButton("<html><center><b style='font-size:14px'>" + texto + "</b><br><small>" + descricao + "</small></center></html>");
        btn.setBackground(new Color(0, 50, 100));
        btn.setForeground(COR_TEXTO);
        btn.setFont(new Font("Arial", Font.PLAIN, 13));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_AZUL_CLARO, 1),
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(acao);

        // Efeito hover
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(0, 80, 160));
                btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COR_DOURADO, 2),
                    BorderFactory.createEmptyBorder(14, 9, 14, 9)
                ));
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(0, 50, 100));
                btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COR_AZUL_CLARO, 1),
                    BorderFactory.createEmptyBorder(15, 10, 15, 10)
                ));
            }
        });

        return btn;
    }

    private JPanel criarPainelRodape() {
        JPanel painel = new JPanel();
        painel.setBackground(new Color(0, 10, 30));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        JLabel lblRodape = new JLabel("FIFA Ultimate Team © 2025 - Projeto Java 11º Ano");
        lblRodape.setForeground(new Color(100, 130, 160));
        lblRodape.setFont(new Font("Arial", Font.ITALIC, 11));
        painel.add(lblRodape);
        return painel;
    }

    // Ações dos botões
    private void abrirPlantel() {
        new JanelaPlantel(clube, mercado, this).setVisible(true);
        this.setVisible(false);
    }

    private void abrirEquipaTitular() {
        new JanelaEquipaTitular(clube, mercado, this).setVisible(true);
        this.setVisible(false);
    }

    private void abrirMercado() {
        new JanelaMercado(clube, mercado, this).setVisible(true);
        this.setVisible(false);
    }

    private void abrirSimuladorJogo() {
        new JanelaJogo(clube, mercado, this).setVisible(true);
        this.setVisible(false);
    }

    private void guardarJogo() {
        GestorFicheiros.guardarClube(clube);
        GestorFicheiros.guardarMercado(mercado);
        JOptionPane.showMessageDialog(this,
            "✅ Jogo guardado com sucesso!",
            "Guardado",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public void atualizarInfo() {
        // Recria a interface para atualizar moedas e plantel
        getContentPane().removeAll();
        criarInterface();
        revalidate();
        repaint();
    }

    private void sair() {
        int resposta = JOptionPane.showConfirmDialog(this,
            "Tens a certeza que queres sair?\n(O jogo não será guardado automaticamente)",
            "Sair",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        if (resposta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
