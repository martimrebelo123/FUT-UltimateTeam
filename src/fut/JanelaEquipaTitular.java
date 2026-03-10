package fut;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class JanelaEquipaTitular extends JFrame {

    private Clube clube;
    private Mercado mercado;
    private MenuPrincipal menuPrincipal;
    private JTable tabelaPlantel;
    private JTable tabelaTitulares;
    private DefaultTableModel modeloPlantel;
    private DefaultTableModel modeloTitulares;
    private JLabel lblOverall;

    private static final Color COR_FUNDO = new Color(0, 20, 50);
    private static final Color COR_DOURADO = new Color(200, 155, 60);
    private static final Color COR_TEXTO = Color.WHITE;

    public JanelaEquipaTitular(Clube clube, Mercado mercado, MenuPrincipal menu) {
        this.clube = clube;
        this.mercado = mercado;
        this.menuPrincipal = menu;
        configurarJanela();
        criarInterface();
    }

    private void configurarJanela() {
        setTitle("⭐ Equipa Titular");
        setSize(950, 580);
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
        JLabel lblTitulo = new JLabel("⭐ EQUIPA TITULAR", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial Black", Font.BOLD, 22));
        lblTitulo.setForeground(COR_DOURADO);
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Centro - duas tabelas
        JPanel painelCentro = new JPanel(new GridLayout(1, 2, 15, 0));
        painelCentro.setBackground(COR_FUNDO);

        // Tabela plantel (esquerda)
        JPanel painelEsquerda = new JPanel(new BorderLayout(5, 5));
        painelEsquerda.setBackground(COR_FUNDO);
        JLabel lblPlantel = new JLabel("📋 Plantel Disponível", SwingConstants.CENTER);
        lblPlantel.setForeground(COR_TEXTO);
        lblPlantel.setFont(new Font("Arial", Font.BOLD, 13));

        String[] colsPlantel = {"Nome", "Pos", "OVR"};
        modeloPlantel = new DefaultTableModel(colsPlantel, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelaPlantel = criarTabela(modeloPlantel);
        atualizarPlantel();

        JScrollPane scrollPlantel = new JScrollPane(tabelaPlantel);
        scrollPlantel.getViewport().setBackground(new Color(0, 30, 70));

        JButton btnAdicionar = criarBotao("➡ Adicionar à Titular");
        btnAdicionar.addActionListener(e -> adicionarTitular());

        painelEsquerda.add(lblPlantel, BorderLayout.NORTH);
        painelEsquerda.add(scrollPlantel, BorderLayout.CENTER);
        painelEsquerda.add(btnAdicionar, BorderLayout.SOUTH);

        // Tabela titulares (direita)
        JPanel painelDireita = new JPanel(new BorderLayout(5, 5));
        painelDireita.setBackground(COR_FUNDO);

        lblOverall = new JLabel("⭐ Titulares: " + clube.getEquipaTitular().getTitulares().size() + "/11 | OVR: " + clube.getEquipaTitular().getOverallEquipa(), SwingConstants.CENTER);
        lblOverall.setForeground(COR_DOURADO);
        lblOverall.setFont(new Font("Arial", Font.BOLD, 13));

        String[] colsTitulares = {"Nome", "Pos", "OVR"};
        modeloTitulares = new DefaultTableModel(colsTitulares, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelaTitulares = criarTabela(modeloTitulares);
        atualizarTitulares();

        JScrollPane scrollTitulares = new JScrollPane(tabelaTitulares);
        scrollTitulares.getViewport().setBackground(new Color(0, 30, 70));

        JButton btnRemover = criarBotao("⬅ Remover da Titular");
        btnRemover.addActionListener(e -> removerTitular());

        painelDireita.add(lblOverall, BorderLayout.NORTH);
        painelDireita.add(scrollTitulares, BorderLayout.CENTER);
        painelDireita.add(btnRemover, BorderLayout.SOUTH);

        painelCentro.add(painelEsquerda);
        painelCentro.add(painelDireita);
        painelPrincipal.add(painelCentro, BorderLayout.CENTER);

        // Voltar
        JButton btnVoltar = criarBotao("⬅ Voltar ao Menu");
        btnVoltar.addActionListener(e -> voltar());
        JPanel painelSul = new JPanel();
        painelSul.setBackground(COR_FUNDO);
        painelSul.add(btnVoltar);
        painelPrincipal.add(painelSul, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    private JTable criarTabela(DefaultTableModel modelo) {
        JTable t = new JTable(modelo);
        t.setBackground(new Color(0, 30, 70));
        t.setForeground(COR_TEXTO);
        t.setFont(new Font("Arial", Font.PLAIN, 13));
        t.setRowHeight(28);
        t.getTableHeader().setBackground(new Color(0, 10, 30));
        t.getTableHeader().setForeground(COR_DOURADO);
        t.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        t.setSelectionBackground(new Color(0, 80, 160));
        t.setGridColor(new Color(0, 50, 100));
        return t;
    }

    private void atualizarPlantel() {
        modeloPlantel.setRowCount(0);
        for (Jogador j : clube.getPlantel()) {
            if (!clube.getEquipaTitular().getTitulares().contains(j)) {
                modeloPlantel.addRow(new Object[]{j.getNome(), j.getPosicao(), j.getOverall()});
            }
        }
    }

    private void atualizarTitulares() {
        modeloTitulares.setRowCount(0);
        for (Jogador j : clube.getEquipaTitular().getTitulares()) {
            modeloTitulares.addRow(new Object[]{j.getNome(), j.getPosicao(), j.getOverall()});
        }
        lblOverall.setText("⭐ Titulares: " + clube.getEquipaTitular().getTitulares().size() + "/11 | OVR: " + clube.getEquipaTitular().getOverallEquipa());
    }

    private void adicionarTitular() {
        int linha = tabelaPlantel.getSelectedRow();
        if (linha == -1) { JOptionPane.showMessageDialog(this, "Seleciona um jogador!", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        if (clube.getEquipaTitular().getTitulares().size() >= 11) {
            JOptionPane.showMessageDialog(this, "A equipa titular já está cheia (11 jogadores)!", "Aviso", JOptionPane.WARNING_MESSAGE); return;
        }

        // Encontrar jogador do plantel que não está na titular
        int idx = 0;
        for (Jogador j : clube.getPlantel()) {
            if (!clube.getEquipaTitular().getTitulares().contains(j)) {
                if (idx == linha) {
                    clube.getEquipaTitular().adicionarTitular(j);
                    break;
                }
                idx++;
            }
        }
        atualizarPlantel();
        atualizarTitulares();
    }

    private void removerTitular() {
        int linha = tabelaTitulares.getSelectedRow();
        if (linha == -1) { JOptionPane.showMessageDialog(this, "Seleciona um jogador!", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        Jogador j = clube.getEquipaTitular().getTitulares().get(linha);
        clube.getEquipaTitular().getTitulares().remove(j);
        atualizarPlantel();
        atualizarTitulares();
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
