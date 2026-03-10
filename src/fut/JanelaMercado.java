package fut;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class JanelaMercado extends JFrame {

    private Clube clube;
    private Mercado mercado;
    private MenuPrincipal menuPrincipal;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JLabel lblMoedas;

    private static final Color COR_FUNDO = new Color(0, 20, 50);
    private static final Color COR_DOURADO = new Color(200, 155, 60);
    private static final Color COR_TEXTO = Color.WHITE;

    public JanelaMercado(Clube clube, Mercado mercado, MenuPrincipal menu) {
        this.clube = clube;
        this.mercado = mercado;
        this.menuPrincipal = menu;
        configurarJanela();
        criarInterface();
    }

    private void configurarJanela() {
        setTitle("🛒 Mercado de Transferências");
        setSize(850, 580);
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
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(COR_FUNDO);

        JLabel lblTitulo = new JLabel("🛒 MERCADO DE TRANSFERÊNCIAS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial Black", Font.BOLD, 20));
        lblTitulo.setForeground(COR_DOURADO);

        lblMoedas = new JLabel("💰 Moedas: " + clube.getMoedas(), SwingConstants.CENTER);
        lblMoedas.setFont(new Font("Arial", Font.BOLD, 14));
        lblMoedas.setForeground(new Color(100, 220, 100));

        painelTopo.add(lblTitulo, BorderLayout.CENTER);
        painelTopo.add(lblMoedas, BorderLayout.SOUTH);
        painelPrincipal.add(painelTopo, BorderLayout.NORTH);

        // Filtros
        JPanel painelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        painelFiltros.setBackground(COR_FUNDO);

        JLabel lblFiltro = new JLabel("Filtrar por raridade:");
        lblFiltro.setForeground(COR_TEXTO);
        lblFiltro.setFont(new Font("Arial", Font.PLAIN, 13));

        String[] opcoes = {"Todos", "Ouro", "Prata", "Bronze"};
        JComboBox<String> comboFiltro = new JComboBox<>(opcoes);
        comboFiltro.setBackground(new Color(0, 50, 100));
        comboFiltro.setForeground(COR_TEXTO);
        comboFiltro.addActionListener(e -> filtrarTabela((String) comboFiltro.getSelectedItem()));

        painelFiltros.add(lblFiltro);
        painelFiltros.add(comboFiltro);
        painelPrincipal.add(painelFiltros, BorderLayout.NORTH);

        // Reorganizar layout
        JPanel painelConteudo = new JPanel(new BorderLayout(10, 10));
        painelConteudo.setBackground(COR_FUNDO);
        painelConteudo.add(painelTopo, BorderLayout.NORTH);
        painelConteudo.add(painelFiltros, BorderLayout.CENTER);
        painelPrincipal.add(painelConteudo, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"Nome", "Posição", "OVR", "Raridade", "Velocidade", "Remate", "Passe", "Preço"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        tabela = new JTable(modeloTabela);
        estilizarTabela();
        atualizarTabela(mercado.getJogadoresDisponiveis());

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(new Color(0, 30, 70));
        painelPrincipal.add(scroll, BorderLayout.CENTER);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        painelBotoes.setBackground(COR_FUNDO);

        JButton btnComprar = criarBotao("✅ Comprar Jogador");
        btnComprar.addActionListener(e -> comprarJogador());

        JButton btnVoltar = criarBotao("⬅ Voltar");
        btnVoltar.addActionListener(e -> voltar());

        painelBotoes.add(btnComprar);
        painelBotoes.add(btnVoltar);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    private void estilizarTabela() {
        tabela.setBackground(new Color(0, 30, 70));
        tabela.setForeground(COR_TEXTO);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setRowHeight(28);
        tabela.getTableHeader().setBackground(new Color(0, 10, 30));
        tabela.getTableHeader().setForeground(COR_DOURADO);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabela.setSelectionBackground(new Color(0, 80, 160));
        tabela.setGridColor(new Color(0, 50, 100));
    }

    private void atualizarTabela(java.util.ArrayList<Jogador> jogadores) {
        modeloTabela.setRowCount(0);
        for (Jogador j : jogadores) {
            modeloTabela.addRow(new Object[]{
                j.getNome(), j.getPosicao(), j.getOverall(), j.getRaridade(),
                j.getVelocidade(), j.getRemate(), j.getPasse(),
                j.getPreco() + " 🪙"
            });
        }
    }

    private void filtrarTabela(String raridade) {
        if (raridade.equals("Todos")) {
            atualizarTabela(mercado.getJogadoresDisponiveis());
        } else {
            atualizarTabela(mercado.filtrarPorRaridade(raridade));
        }
    }

    private void comprarJogador() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Seleciona um jogador!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Encontrar o jogador selecionado
        String nome = (String) modeloTabela.getValueAt(linha, 0);
        Jogador jogadorSelecionado = null;
        for (Jogador j : mercado.getJogadoresDisponiveis()) {
            if (j.getNome().equals(nome)) { jogadorSelecionado = j; break; }
        }
        if (jogadorSelecionado == null) return;

        if (clube.getMoedas() < jogadorSelecionado.getPreco()) {
            JOptionPane.showMessageDialog(this,
                "❌ Moedas insuficientes!\nNecessitas: " + jogadorSelecionado.getPreco() + " 🪙\nTens: " + clube.getMoedas() + " 🪙",
                "Sem moedas", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this,
            "Comprar " + jogadorSelecionado.getNome() + " por " + jogadorSelecionado.getPreco() + " moedas?",
            "Confirmar Compra", JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            mercado.removerJogador(jogadorSelecionado);
            clube.comprarJogador(jogadorSelecionado);
            lblMoedas.setText("💰 Moedas: " + clube.getMoedas());
            atualizarTabela(mercado.getJogadoresDisponiveis());
            JOptionPane.showMessageDialog(this,
                "✅ " + jogadorSelecionado.getNome() + " comprado com sucesso!",
                "Comprado!", JOptionPane.INFORMATION_MESSAGE);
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
