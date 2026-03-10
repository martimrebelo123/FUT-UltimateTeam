package fut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    private static final Color COR_FUNDO = new Color(0, 20, 50);
    private static final Color COR_DOURADO = new Color(200, 155, 60);
    private static final Color COR_TEXTO = Color.WHITE;

    public Main() {
        configurarJanela();
        criarInterface();
    }

    private void configurarJanela() {
        setTitle("⚽ FIFA Ultimate Team");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void criarInterface() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_FUNDO);

        // Topo com título
        JPanel painelTopo = new JPanel(new GridLayout(3, 1, 5, 5));
        painelTopo.setBackground(new Color(0, 10, 30));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));

        JLabel lblFut = new JLabel("FIFA", SwingConstants.CENTER);
        lblFut.setFont(new Font("Arial Black", Font.BOLD, 50));
        lblFut.setForeground(COR_DOURADO);

        JLabel lblUltimate = new JLabel("ULTIMATE TEAM", SwingConstants.CENTER);
        lblUltimate.setFont(new Font("Arial Black", Font.BOLD, 26));
        lblUltimate.setForeground(COR_TEXTO);

        JLabel lblSub = new JLabel("Projeto Java - 11º Ano ⚽", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.ITALIC, 14));
        lblSub.setForeground(new Color(100, 150, 200));

        painelTopo.add(lblFut);
        painelTopo.add(lblUltimate);
        painelTopo.add(lblSub);
        painel.add(painelTopo, BorderLayout.NORTH);

        // Centro - botões
        JPanel painelCentro = new JPanel(new GridBagLayout());
        painelCentro.setBackground(COR_FUNDO);
        painelCentro.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.weightx = 1;

        // Botão Novo Jogo
        JButton btnNovo = criarBotaoGrande("🆕  NOVO JOGO", new Color(0, 120, 50));
        btnNovo.addActionListener(e -> novoJogo());
        gbc.gridy = 0;
        painelCentro.add(btnNovo, gbc);

        // Botão Continuar
        JButton btnContinuar = criarBotaoGrande("▶  CONTINUAR JOGO", new Color(0, 80, 160));
        btnContinuar.addActionListener(e -> continuarJogo());
        gbc.gridy = 1;
        painelCentro.add(btnContinuar, gbc);

        // Botão Sair
        JButton btnSair = criarBotaoGrande("🚪  SAIR", new Color(120, 20, 20));
        btnSair.addActionListener(e -> System.exit(0));
        gbc.gridy = 2;
        painelCentro.add(btnSair, gbc);

        painel.add(painelCentro, BorderLayout.CENTER);
        add(painel);
    }

    private JButton criarBotaoGrande(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(COR_TEXTO);
        btn.setFont(new Font("Arial Black", Font.BOLD, 15));
        btn.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        return btn;
    }

    private void novoJogo() {
        String nomeClube = JOptionPane.showInputDialog(this,
            "Como se chama o teu clube?",
            "Novo Jogo", JOptionPane.QUESTION_MESSAGE);

        if (nomeClube == null || nomeClube.trim().isEmpty()) return;

        Clube clube = new Clube(nomeClube.trim());
        Mercado mercado = new Mercado();

        // Dar alguns jogadores grátis para começar
        Jogador jogadorInicial1 = new Jogador("Starter GR", "GR", "Portugal", nomeClube, 50, 20, 55, 45, 70, 65);
        Jogador jogadorInicial2 = new Jogador("Starter DEF", "DEF", "Portugal", nomeClube, 60, 40, 58, 55, 68, 70);
        Jogador jogadorInicial3 = new Jogador("Starter MC", "MC", "Portugal", nomeClube, 65, 58, 65, 62, 55, 62);
        Jogador jogadorInicial4 = new Jogador("Starter AVA", "AVA", "Portugal", nomeClube, 70, 68, 60, 65, 35, 65);

        clube.adicionarJogadorGratis(jogadorInicial1);
        clube.adicionarJogadorGratis(jogadorInicial2);
        clube.adicionarJogadorGratis(jogadorInicial3);
        clube.adicionarJogadorGratis(jogadorInicial4);

        JOptionPane.showMessageDialog(this,
            "✅ Clube '" + nomeClube + "' criado!\n\n" +
            "💰 Moedas iniciais: 50.000\n" +
            "👥 4 jogadores starter adicionados ao plantel\n\n" +
            "Vai ao Mercado para comprar melhores jogadores!",
            "Bem-vindo!", JOptionPane.INFORMATION_MESSAGE);

        abrirMenuPrincipal(clube, mercado);
    }

    private void continuarJogo() {
        if (!GestorFicheiros.existeFicheiro()) {
            JOptionPane.showMessageDialog(this,
                "❌ Não existe nenhum jogo guardado!\nCria um novo jogo primeiro.",
                "Sem jogo guardado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Clube clube = GestorFicheiros.carregarClube();
        Mercado mercado = GestorFicheiros.carregarMercado();

        if (clube == null) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar o jogo!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
            "✅ Jogo carregado!\n\nClube: " + clube.getNome() + "\n💰 Moedas: " + clube.getMoedas() + "\n👥 Jogadores: " + clube.getPlantel().size(),
            "Jogo Carregado", JOptionPane.INFORMATION_MESSAGE);

        abrirMenuPrincipal(clube, mercado);
    }

    private void abrirMenuPrincipal(Clube clube, Mercado mercado) {
        MenuPrincipal menu = new MenuPrincipal(clube, mercado);
        menu.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        // Look and feel do sistema
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.setVisible(true);
        });
    }
}
