package fut;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class JanelaPlantel extends JFrame {

    private Clube clube;
    private Mercado mercado;
    private MenuPrincipal menuPrincipal;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private static final Color COR_FUNDO = new Color(0, 20, 50);
    private static final Color COR_DOURADO = new Color(200, 155, 60);
    private static final Color COR_TEXTO = Color.WHITE;

    public JanelaPlantel(Clube clube, Mercado mercado, MenuPrincipal menu) {
        this.clube = clube;
        this.mercado = mercado;
        this.menuPrincipal = menu;
        configurarJanela();
        criarInterface();
    }

    private void configurarJanela() {
        setTitle("👥 Plantel - " + clube.getNome());
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { voltar(); }
        });
    }

    private void criarInterface() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBackground(COR_FUNDO);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Topo
        JLabel lblTitulo = new JLabel("👥 O MEU PLANTEL", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial Black", Font.BOLD, 22));
        lblTitulo.setForeground(COR_DOURADO);
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Tabela de jogadores
        String[] colunas = {"Nome", "Posição", "OVR", "Raridade", "País", "Clube", "Preço"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };

        tabela = new JTable(modeloTabela);
        tabela.setBackground(new Color(0, 30, 70));
        tabela.setForeground(COR_TEXTO);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setRowHeight(28);
        tabela.getTableHeader().setBackground(new Color(0, 10, 30));
        tabela.getTableHeader().setForeground(COR_DOURADO);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabela.setSelectionBackground(new Color(0, 80, 160));
        tabela.setGridColor(new Color(0, 50, 100));

        atualizarTabela();

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBackground(COR_FUNDO);
        scroll.getViewport().setBackground(new Color(0, 30, 70));
        painelPrincipal.add(scroll, BorderLayout.CENTER);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        painelBotoes.setBackground(COR_FUNDO);

        JButton btnVender = criarBotao("💸 Vender Jogador");
        btnVender.addActionListener(e -> venderJogadorSelecionado());

        JButton btnVoltar = criarBotao("⬅ Voltar");
        btnVoltar.addActionListener(e -> voltar());

        painelBotoes.add(btnVender);
        painelBotoes.add(btnVoltar);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        for (Jogador j : clube.getPlantel()) {
            modeloTabela.addRow(new Object[]{
                j.getNome(), j.getPosicao(), j.getOverall(),
                j.getRaridade(), j.getNacionalidade(), j.getClube(),
                j.getPreco() + " 🪙"
            });
        }
    }

    private void venderJogadorSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Seleciona um jogador primeiro!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Jogador j = clube.getPlantel().get(linha);
        int resposta = JOptionPane.showConfirmDialog(this,
            "Vender " + j.getNome() + " por " + j.getPreco() + " moedas?",
            "Confirmar Venda", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            mercado.adicionarJogador(j);
            clube.venderJogador(j);
            atualizarTabela();
            JOptionPane.showMessageDialog(this,
                "✅ " + j.getNome() + " vendido!\n💰 +" + j.getPreco() + " moedas",
                "Vendido!", JOptionPane.INFORMATION_MESSAGE);
        }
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
