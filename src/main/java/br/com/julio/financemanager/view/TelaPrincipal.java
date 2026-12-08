
package br.com.julio.financemanager.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import br.com.julio.financemanager.controller.MovimentacaoController;
import br.com.julio.financemanager.model.Movimentacao;
import br.com.julio.financemanager.model.TipoMovimentacao;

public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color AZUL_ESCURO = new Color(22, 32, 51);
    private final Color AZUL = new Color(48, 105, 190);
    private final Color AZUL_CLARO = new Color(235, 242, 252);
    private final Color FUNDO = new Color(245, 247, 251);
    private final Color VERDE = new Color(32, 155, 110);
    private final Color VERMELHO = new Color(210, 75, 75);
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color CINZA = new Color(125, 135, 150);

    private final MovimentacaoController movimentacaoController =
            new MovimentacaoController();

    private JLabel saldoValor;
    private JLabel receitasValor;
    private JLabel despesasValor;

    private DefaultTableModel modeloMovimentacoes;

    public TelaPrincipal() {

        setTitle("Finance Manager");
        setSize(1150, 750);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(criarMenu(), BorderLayout.WEST);
        add(criarConteudo(), BorderLayout.CENTER);

        carregarDados();
    }

    private JPanel criarMenu() {

        JPanel menu = new JPanel();

        menu.setPreferredSize(new Dimension(230, 0));
        menu.setBackground(AZUL_ESCURO);
        menu.setLayout(new BorderLayout());
        menu.setBorder(
            BorderFactory.createEmptyBorder(25, 15, 25, 15)
        );

        JPanel topo = new JPanel(new GridLayout(2, 1, 0, 8));
        topo.setBackground(AZUL_ESCURO);

        JLabel titulo = new JLabel("FINANCE MANAGER");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitulo = new JLabel("GESTÃO FINANCEIRA");
        subtitulo.setForeground(new Color(160, 175, 195));
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 10));
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);

        topo.add(titulo);
        topo.add(subtitulo);

        JPanel navegacao = new JPanel();
        navegacao.setBackground(AZUL_ESCURO);
        navegacao.setLayout(new javax.swing.BoxLayout(
            navegacao, javax.swing.BoxLayout.Y_AXIS
        ));
        navegacao.setBorder(
            BorderFactory.createEmptyBorder(35, 0, 0, 0)
        );

        navegacao.add(criarBotao("Visão Geral", true));
        navegacao.add(criarBotao("Movimentações", false));
        navegacao.add(criarBotao("Categorias", false));
        navegacao.add(criarBotao("Relatórios", false));
        navegacao.add(criarBotao("Configurações", false));

        JLabel rodape = new JLabel("Finance Manager v1.0");
        rodape.setForeground(new Color(140, 155, 175));
        rodape.setFont(new Font("Arial", Font.PLAIN, 11));
        rodape.setHorizontalAlignment(SwingConstants.CENTER);

        menu.add(topo, BorderLayout.NORTH);
        menu.add(navegacao, BorderLayout.CENTER);
        menu.add(rodape, BorderLayout.SOUTH);

        return menu;
    }

    private JButton criarBotao(String texto, boolean ativo) {

        JButton botao = new JButton("   " + texto);

        botao.setForeground(
            ativo ? Color.WHITE : new Color(205, 215, 230)
        );

        botao.setBackground(
            ativo ? AZUL : AZUL_ESCURO
        );

        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);
        botao.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        botao.setMaximumSize(new Dimension(
            Integer.MAX_VALUE, 48
        ));

        botao.setPreferredSize(new Dimension(200, 48));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {

                if (!ativo) {
                    botao.setBackground(new Color(38, 53, 78));
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {

                if (!ativo) {
                    botao.setBackground(AZUL_ESCURO);
                }
            }
        });

        botao.addActionListener(e -> {

            if (texto.equals("Categorias")) {

                new TelaCategorias().setVisible(true);

            } else if (texto.equals("Movimentações")) {

                new TelaMovimentacoes(this::atualizarDashboard)
                        .setVisible(true);

            } else if (texto.equals("Relatórios")) {

                new TelaRelatorios().setVisible(true);

            } else if (texto.equals("Configurações")) {

                new TelaConfiguracoes().setVisible(true);

            } else if (texto.equals("Visão Geral")) {

                atualizarDashboard();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Essa funcionalidade será implementada em breve!",
                    "Em desenvolvimento",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        return botao;
    }

    private JPanel criarConteudo() {

        JPanel conteudo = new JPanel(new BorderLayout(20, 25));

        conteudo.setBackground(FUNDO);
        conteudo.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 25, 30)
        );

        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(FUNDO);

        JLabel titulo = new JLabel("Visão Geral");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(AZUL_ESCURO);

        JLabel descricao = new JLabel(
            "Acompanhe o resumo das suas finanças"
        );

        descricao.setFont(new Font("Arial", Font.PLAIN, 13));
        descricao.setForeground(CINZA);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 5));
        textos.setBackground(FUNDO);
        textos.add(titulo);
        textos.add(descricao);

        cabecalho.add(textos, BorderLayout.WEST);

        JPanel indicadores = new JPanel(
            new GridLayout(1, 3, 18, 18)
        );

        indicadores.setBackground(FUNDO);

        saldoValor = new JLabel("R$ 0,00");
        receitasValor = new JLabel("R$ 0,00");
        despesasValor = new JLabel("R$ 0,00");

        indicadores.add(
            criarCard("SALDO ATUAL", saldoValor, AZUL)
        );

        indicadores.add(
            criarCard("RECEITAS", receitasValor, VERDE)
        );

        indicadores.add(
            criarCard("DESPESAS", despesasValor, VERMELHO)
        );

        JPanel painelTabela = criarPainelTabela();

        JPanel centro = new JPanel(new BorderLayout(0, 22));
        centro.setBackground(FUNDO);

        centro.add(indicadores, BorderLayout.NORTH);
        centro.add(painelTabela, BorderLayout.CENTER);

        conteudo.add(cabecalho, BorderLayout.NORTH);
        conteudo.add(centro, BorderLayout.CENTER);

        return conteudo;
    }

    private JPanel criarCard(
            String titulo, JLabel valorLabel, Color cor) {

        JPanel card = new JPanel(new BorderLayout(0, 15));

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(
                0, 4, 0, 0, cor
            ),
            BorderFactory.createEmptyBorder(
                22, 20, 22, 20
            )
        ));

        JLabel texto = new JLabel(titulo);
        texto.setFont(new Font("Arial", Font.BOLD, 12));
        texto.setForeground(CINZA);

        valorLabel.setFont(
            new Font("Arial", Font.BOLD, 24)
        );

        valorLabel.setForeground(cor);

        card.add(texto, BorderLayout.NORTH);
        card.add(valorLabel, BorderLayout.CENTER);

        return card;
    }

    private JPanel criarPainelTabela() {

        JPanel painel = new JPanel(new BorderLayout(0, 18));

        painel.setBackground(Color.WHITE);
        painel.setBorder(
            BorderFactory.createEmptyBorder(22, 22, 22, 22)
        );

        JLabel titulo = new JLabel("Movimentações recentes");

        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setForeground(TEXTO);

        JLabel descricao = new JLabel(
            "Confira as últimas movimentações cadastradas"
        );

        descricao.setFont(new Font("Arial", Font.PLAIN, 12));
        descricao.setForeground(CINZA);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 5));
        cabecalho.setBackground(Color.WHITE);

        cabecalho.add(titulo);
        cabecalho.add(descricao);

        String[] colunas = {
            "Data", "Descrição", "Categoria", "Tipo", "Valor"
        };

        modeloMovimentacoes = new DefaultTableModel(colunas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabela = new JTable(modeloMovimentacoes);

        tabela.setRowHeight(38);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setForeground(TEXTO);
        tabela.setBackground(Color.WHITE);
        tabela.setGridColor(new Color(235, 238, 243));
        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);
        tabela.setSelectionBackground(AZUL_CLARO);
        tabela.setSelectionForeground(TEXTO);
        tabela.setFillsViewportHeight(true);

        tabela.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader cabecalhoTabela = tabela.getTableHeader();

        cabecalhoTabela.setPreferredSize(new Dimension(0, 42));
        cabecalhoTabela.setBackground(new Color(239, 243, 249));
        cabecalhoTabela.setForeground(AZUL_ESCURO);
        cabecalhoTabela.setFont(
            new Font("Arial", Font.BOLD, 12)
        );
        cabecalhoTabela.setReorderingAllowed(false);

        DefaultTableCellRenderer renderizador =
                new DefaultTableCellRenderer() {

            private static final long serialVersionUID = 1L;

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
                );

                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

                if (!isSelected) {
                    setBackground(
                        row % 2 == 0
                            ? Color.WHITE
                            : new Color(249, 250, 252)
                    );

                    setForeground(TEXTO);
                }

                if (column == 0 || column == 3) {
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else if (column == 4) {
                    setHorizontalAlignment(SwingConstants.RIGHT);
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                }

                if (column == 3 && value != null && !isSelected) {

                    if (value.toString().equals("RECEITA")) {
                        setForeground(VERDE);
                    } else if (value.toString().equals("DESPESA")) {
                        setForeground(VERMELHO);
                    }
                }

                return this;
            }
        };

        for (int i = 0; i < tabela.getColumnCount(); i++) {
            tabela.getColumnModel().getColumn(i)
                    .setCellRenderer(renderizador);
        }

        tabela.getColumnModel().getColumn(0).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(230);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(160);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(110);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(130);

        JScrollPane scroll = new JScrollPane(tabela);

        scroll.setBorder(
            BorderFactory.createLineBorder(
                new Color(230, 234, 240)
            )
        );

        scroll.getViewport().setBackground(Color.WHITE);

        painel.add(cabecalho, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);

        return painel;
    }

    private void carregarDados() {

        try {

            List<Movimentacao> movimentacoes =
                    new ArrayList<>(
                        movimentacaoController.listarTodas()
                    );

            BigDecimal receitas = BigDecimal.ZERO;
            BigDecimal despesas = BigDecimal.ZERO;

            for (Movimentacao movimentacao : movimentacoes) {

                if (movimentacao.getCategoria().getTipo()
                        == TipoMovimentacao.RECEITA) {

                    receitas = receitas.add(
                        movimentacao.getValor()
                    );

                } else if (movimentacao.getCategoria().getTipo()
                        == TipoMovimentacao.DESPESA) {

                    despesas = despesas.add(
                        movimentacao.getValor()
                    );
                }
            }

            BigDecimal saldo = receitas.subtract(despesas);

            NumberFormat formatoMoeda =
                    NumberFormat.getCurrencyInstance(
                        new Locale("pt", "BR")
                    );

            saldoValor.setText(formatoMoeda.format(saldo));
            receitasValor.setText(formatoMoeda.format(receitas));
            despesasValor.setText(formatoMoeda.format(despesas));

            movimentacoes.sort(
                Comparator.comparing(
                    Movimentacao::getData,
                    Comparator.nullsLast(
                        Comparator.reverseOrder()
                    )
                )
            );

            modeloMovimentacoes.setRowCount(0);

            DateTimeFormatter formatoData =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy");

            for (Movimentacao movimentacao : movimentacoes) {

                modeloMovimentacoes.addRow(new Object[] {
                    movimentacao.getData().format(formatoData),
                    movimentacao.getDescricao(),
                    movimentacao.getCategoria().getNome(),
                    movimentacao.getCategoria().getTipo(),
                    formatoMoeda.format(movimentacao.getValor())
                });
            }

            if (movimentacoes.isEmpty()) {

                modeloMovimentacoes.addRow(new Object[] {
                    "-", "Nenhuma movimentação cadastrada",
                    "-", "-", "-"
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar o dashboard: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void atualizarDashboard() {
        carregarDados();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}
