package fut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class JanelaJogo extends JFrame {

    private Clube clube;
    private Mercado mercado;
    private MenuPrincipal menuPrincipal;

    private static final Color COR_FUNDO = new Color(0, 20, 50);
    private static final Color COR_DOURADO = new Color(200, 155, 60);
    private static final Color COR_TEXTO = Color.WHITE;

    // Adversários predefinidos
    private String[] nomesAdversarios = {"FC Barcelona", "Real Madrid", "Manchester City", "Bayern Munich", "Paris Saint-Germain", "Liverpool FC", "Juventus"};
    private int[] overallAdversarios = {88, 89, 90, 87, 86, 85, 83};

    public JanelaJogo(Clube clube, Mercado mercado, MenuPrincipal menu) {
        this.clube = clube;
        this.mercado = mercado;
        this.menuPrincipal = menu;
        configurarJanela();
        criarInterface();
    }

    private void configurarJanela() {
        setTitle("⚽ Simular Jogo");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { voltar(); }
        });
    }

    private void criarInterface() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBackground(COR_FUNDO);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 25, 15, 25));

        // Título
        JLabel lblTitulo = new JLabel("⚽ SIMULAR JOGO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial Black", Font.BOLD, 24));
        lblTitulo.setForeground(COR_DOURADO);
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Centro
        JPanel painelCentro = new JPanel();
        painelCentro.setLayout(new BoxLayout(painelCentro, BoxLayout.Y_AXIS));
        painelCentro.setBackground(COR_FUNDO);
        painelCentro.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        // Info do clube
        JPanel painelClube = new JPanel(new GridLayout(2, 1, 5, 5));
        painelClube.setBackground(new Color(0, 40, 90));
        painelClube.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_DOURADO, 1),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel lblMeuClube = new JLabel("🏟 O TUO CLUBE: " + clube.getNome(), SwingConstants.CENTER);
        lblMeuClube.setFont(new Font("Arial", Font.BOLD, 16));
        lblMeuClube.setForeground(COR_TEXTO);

        JLabel lblOvrClube = new JLabel("Overall da equipa: " + clube.getEquipaTitular().getOverallEquipa() + " OVR | Titulares: " + clube.getEquipaTitular().getTitulares().size() + "/11", SwingConstants.CENTER);
        lblOvrClube.setFont(new Font("Arial", Font.PLAIN, 13));
        lblOvrClube.setForeground(new Color(150, 200, 255));

        painelClube.add(lblMeuClube);
        painelClube.add(lblOvrClube);
        painelCentro.add(painelClube);
        painelCentro.add(Box.createVerticalStrut(20));

        // Escolha do adversário
        JLabel lblEscolha = new JLabel("Escolhe o adversário:", SwingConstants.LEFT);
        lblEscolha.setFont(new Font("Arial", Font.BOLD, 14));
        lblEscolha.setForeground(COR_TEXTO);
        lblEscolha.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelCentro.add(lblEscolha);
        painelCentro.add(Box.createVerticalStrut(8));

        // Lista de adversários
        String[] opcoesAdversarios = new String[nomesAdversarios.length];
        for (int i = 0; i < nomesAdversarios.length; i++) {
            opcoesAdversarios[i] = nomesAdversarios[i] + " (" + overallAdversarios[i] + " OVR)";
        }

        JComboBox<String> comboAdversario = new JComboBox<>(opcoesAdversarios);
        comboAdversario.setBackground(new Color(0, 50, 100));
        comboAdversario.setForeground(COR_TEXTO);
        comboAdversario.setFont(new Font("Arial", Font.PLAIN, 14));
        comboAdversario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        comboAdversario.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelCentro.add(comboAdversario);
        painelCentro.add(Box.createVerticalStrut(30));

        // Botão jogar
        JButton btnJogar = new JButton("⚽ JOGAR AGORA!");
        btnJogar.setBackground(new Color(0, 150, 50));
        btnJogar.setForeground(COR_TEXTO);
        btnJogar.setFont(new Font("Arial Black", Font.BOLD, 16));
        btnJogar.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));
        btnJogar.setFocusPainted(false);
        btnJogar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnJogar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnJogar.addActionListener(e -> {
            if (clube.getEquipaTitular().getTitulares().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Precisas de ter pelo menos 1 jogador na equipa titular!\nVai a 'Equipa Titular' para configurar.", "Sem titulares", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int idx = comboAdversario.getSelectedIndex();
            simularJogo(nomesAdversarios[idx], overallAdversarios[idx]);
        });
        painelCentro.add(btnJogar);

        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        // Botão voltar
        JButton btnVoltar = criarBotao("⬅ Voltar");
        btnVoltar.addActionListener(e -> voltar());
        JPanel painelSul = new JPanel();
        painelSul.setBackground(COR_FUNDO);
        painelSul.add(btnVoltar);
        painelPrincipal.add(painelSul, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    private void simularJogo(String nomeAdversario, int overallAdversario) {
        // Criar equipa adversária
        Equipa adversario = new Equipa(nomeAdversario);
        // Adicionar jogadores fictícios ao adversário
        for (int i = 0; i < 11; i++) {
            int ovr = overallAdversario + (int)(Math.random() * 6 - 3);
            Jogador j = new Jogador("Jogador " + (i+1), "MC", "---", nomeAdversario, ovr, ovr, ovr, ovr, ovr, ovr);
            adversario.adicionarTitular(j);
        }

        Jogo jogo = new Jogo(clube.getEquipaTitular(), adversario);
        jogo.simular();

        // Mostrar resultado
        JDialog dialog = new JDialog(this, "🏆 Resultado", true);
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(COR_FUNDO);
        dialog.setLayout(new BorderLayout());

        JTextArea txtRelatorio = new JTextArea(jogo.getRelatorio());
        txtRelatorio.setBackground(new Color(0, 30, 70));
        txtRelatorio.setForeground(COR_TEXTO);
        txtRelatorio.setFont(new Font("Courier New", Font.PLAIN, 14));
        txtRelatorio.setEditable(false);
        txtRelatorio.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        dialog.add(new JScrollPane(txtRelatorio), BorderLayout.CENTER);

        JButton btnFechar = criarBotao("✅ Fechar");
        btnFechar.addActionListener(e -> dialog.dispose());
        JPanel p = new JPanel();
        p.setBackground(COR_FUNDO);
        p.add(btnFechar);
        dialog.add(p, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(0, 50, 100));
        btn.setForeground(COR_TEXTO);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 120, 215), 1),
            BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void voltar() {
        menuPrincipal.atualizarInfo();
        menuPrincipal.setVisible(true);
        this.dispose();
    }
}
