
package br.com.julio.financemanager.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import br.com.julio.financemanager.controller.MovimentacaoController;
import br.com.julio.financemanager.model.Movimentacao;
import br.com.julio.financemanager.model.TipoMovimentacao;

public class TelaRelatorios extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color AZUL = new Color(45, 105, 190);
    private final Color VERDE = new Color(35, 160, 110);
    private final Color VERMELHO = new Color(210, 75, 75);
    private final Color FUNDO = new Color(242, 245, 250);
    private final Color ESCURO = new Color(25, 35, 55);
    private final Color CINZA = new Color(125, 135, 150);
    private final Color FUNDO_BARRA = new Color(235, 239, 245);

    private final MovimentacaoController controller =
            new MovimentacaoController();

    private JComboBox<String> campoMes;
    private JComboBox<Integer> campoAno;

    private JLabel valorReceitas;
    private JLabel valorDespesas;
    private JLabel valorSaldo;

    private DefaultTableModel modelo;

    private GraficoComparativo grafico;

    private List<Movimentacao> movimentacoes;

    private final NumberFormat formatoMoeda =
            NumberFormat.getCurrencyInstance(
                new Locale("pt", "BR")
            );

    private final String[] meses = {
        "Janeiro", "Fevereiro", "Março",
        "Abril", "Maio", "Junho",
        "Julho", "Agosto", "Setembro",
        "Outubro", "Novembro", "Dezembro"
    };

    public TelaRelatorios() {

        setTitle("Finance Manager - Relatórios");
        setSize(1050, 700);
        setMinimumSize(new Dimension(850, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarConteudo(), BorderLayout.CENTER);

        carregarMovimentacoes();
        atualizarRelatorio();
    }

    private JPanel criarCabecalho() {

        JPanel painel = new JPanel(new BorderLayout(15, 15));

        painel.setBackground(FUNDO);
        painel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 10, 20)
        );

        JLabel titulo = new JLabel("Relatórios Financeiros");

        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(ESCURO);

        JPanel filtros = new JPanel();

        filtros.setBackground(FUNDO);

        campoMes = new JComboBox<>(meses);

        campoAno = new JComboBox<>();

        int anoAtual = LocalDate.now().getYear();

        for (int ano = anoAtual - 5; ano <= anoAtual + 1; ano++) {
            campoAno.addItem(ano);
        }

        campoMes.setSelectedIndex(
            LocalDate.now().getMonthValue() - 1
        );

        campoAno.setSelectedItem(anoAtual);

        campoMes.addActionListener(e -> atualizarRelatorio());
        campoAno.addActionListener(e -> atualizarRelatorio());

        filtros.add(new JLabel("Mês:"));
        filtros.add(campoMes);
        filtros.add(new JLabel("Ano:"));
        filtros.add(campoAno);

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(filtros, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarConteudo() {

        JPanel conteudo = new JPanel(new BorderLayout(15, 15));

        conteudo.setBackground(FUNDO);
        conteudo.setBorder(
            BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        JPanel indicadores = new JPanel(
            new java.awt.GridLayout(1, 3, 15, 15)
        );

        indicadores.setBackground(FUNDO);

        valorReceitas = new JLabel("R$ 0,00");
        valorDespesas = new JLabel("R$ 0,00");
        valorSaldo = new JLabel("R$ 0,00");

        indicadores.add(
            criarCard("Receitas", valorReceitas, VERDE)
        );

        indicadores.add(
            criarCard("Despesas", valorDespesas, VERMELHO)
        );

        indicadores.add(
            criarCard("Saldo", valorSaldo, AZUL)
        );

        grafico = new GraficoComparativo();

        JPanel painelGrafico = new JPanel(new BorderLayout());

        painelGrafico.setBackground(Color.WHITE);
        painelGrafico.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel tituloGrafico =
                new JLabel("Comparativo de receitas e despesas");

        tituloGrafico.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        painelGrafico.add(tituloGrafico, BorderLayout.NORTH);
        painelGrafico.add(grafico, BorderLayout.CENTER);

        String[] colunas = {
            "Categoria", "Tipo", "Total"
        };

        modelo = new DefaultTableModel(colunas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabela = new JTable(modelo);

        tabela.setRowHeight(28);

        tabela.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        JPanel painelTabela = new JPanel(new BorderLayout(0, 10));

        painelTabela.setBackground(Color.WHITE);
        painelTabela.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel tituloTabela =
                new JLabel("Resumo por categoria");

        tituloTabela.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        painelTabela.add(tituloTabela, BorderLayout.NORTH);
        painelTabela.add(
            new JScrollPane(tabela),
            BorderLayout.CENTER
        );

        JPanel inferior = new JPanel(
            new java.awt.GridLayout(1, 2, 15, 15)
        );

        inferior.setBackground(FUNDO);
        inferior.add(painelGrafico);
        inferior.add(painelTabela);

        conteudo.add(indicadores, BorderLayout.NORTH);
        conteudo.add(inferior, BorderLayout.CENTER);

        return conteudo;
    }

    private JPanel criarCard(
            String titulo, JLabel valor, Color cor) {

        JPanel card = new JPanel(
            new java.awt.GridLayout(2, 1, 5, 5)
        );

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, cor),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel texto = new JLabel(titulo);

        texto.setFont(new Font("Arial", Font.PLAIN, 14));
        texto.setForeground(Color.GRAY);

        valor.setFont(new Font("Arial", Font.BOLD, 21));
        valor.setForeground(cor);

        card.add(texto);
        card.add(valor);

        return card;
    }

    private void carregarMovimentacoes() {

        try {

            movimentacoes = controller.listarTodas();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar movimentações: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );

            movimentacoes = List.of();
        }
    }

    private void atualizarRelatorio() {

        if (campoMes == null || campoAno == null
                || valorReceitas == null) {
            return;
        }

        int mes = campoMes.getSelectedIndex() + 1;
        int ano = (Integer) campoAno.getSelectedItem();

        BigDecimal receitas = BigDecimal.ZERO;
        BigDecimal despesas = BigDecimal.ZERO;

        Map<String, BigDecimal> totaisCategorias =
                new LinkedHashMap<>();

        Map<String, TipoMovimentacao> tiposCategorias =
                new LinkedHashMap<>();

        for (Movimentacao movimentacao : movimentacoes) {

            LocalDate data = movimentacao.getData();

            if (data.getMonthValue() == mes
                    && data.getYear() == ano) {

                String nomeCategoria =
                        movimentacao.getCategoria().getNome();

                TipoMovimentacao tipo =
                        movimentacao.getCategoria().getTipo();

                BigDecimal valor = movimentacao.getValor();

                if (tipo == TipoMovimentacao.RECEITA) {
                    receitas = receitas.add(valor);
                } else {
                    despesas = despesas.add(valor);
                }

                String chave = nomeCategoria + " - " + tipo;

                BigDecimal totalAtual =
                        totaisCategorias.getOrDefault(
                            chave, BigDecimal.ZERO
                        );

                totaisCategorias.put(
                    chave,
                    totalAtual.add(valor)
                );

                tiposCategorias.put(chave, tipo);
            }
        }

        BigDecimal saldo = receitas.subtract(despesas);

        valorReceitas.setText(formatoMoeda.format(receitas));
        valorDespesas.setText(formatoMoeda.format(despesas));
        valorSaldo.setText(formatoMoeda.format(saldo));

        if (saldo.compareTo(BigDecimal.ZERO) < 0) {
            valorSaldo.setForeground(VERMELHO);
        } else {
            valorSaldo.setForeground(AZUL);
        }

        grafico.setValores(receitas, despesas);

        modelo.setRowCount(0);

        for (String categoria : totaisCategorias.keySet()) {

            BigDecimal total = totaisCategorias.get(categoria);

            TipoMovimentacao tipo =
                    tiposCategorias.get(categoria);

            modelo.addRow(new Object[] {
                categoria,
                tipo,
                formatoMoeda.format(total)
            });
        }

        if (totaisCategorias.isEmpty()) {

            modelo.addRow(new Object[] {
                "Nenhuma movimentação neste período",
                "-",
                "-"
            });
        }
    }

    private class GraficoComparativo extends JPanel {

        private static final long serialVersionUID = 1L;

        private BigDecimal receitas = BigDecimal.ZERO;
        private BigDecimal despesas = BigDecimal.ZERO;

        public GraficoComparativo() {

            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(350, 300));
        }

        public void setValores(
                BigDecimal receitas, BigDecimal despesas) {

            this.receitas = receitas;
            this.despesas = despesas;

            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int largura = getWidth();
            int altura = getHeight();

            int margemEsquerda = 85;
            int margemDireita = 110;

            int larguraMaxima = largura
                    - margemEsquerda
                    - margemDireita;

            if (larguraMaxima < 20) {
                g2.dispose();
                return;
            }

            BigDecimal maior = receitas.max(despesas);

            if (maior.compareTo(BigDecimal.ZERO) == 0) {
                maior = BigDecimal.ONE;
            }

            int alturaBarra = 22;

            int posicaoReceitas = Math.max(65, altura / 2 - 45);
            int posicaoDespesas = Math.max(115, altura / 2 + 35);

            desenharBarra(
                g2,
                "Receitas",
                receitas,
                maior,
                VERDE,
                posicaoReceitas,
                larguraMaxima,
                margemEsquerda,
                margemDireita,
                alturaBarra
            );

            desenharBarra(
                g2,
                "Despesas",
                despesas,
                maior,
                VERMELHO,
                posicaoDespesas,
                larguraMaxima,
                margemEsquerda,
                margemDireita,
                alturaBarra
            );

            g2.dispose();
        }

        private void desenharBarra(
                Graphics2D g2,
                String titulo,
                BigDecimal valor,
                BigDecimal maior,
                Color cor,
                int centroY,
                int larguraMaxima,
                int margemEsquerda,
                int margemDireita,
                int alturaBarra) {

            int inicioX = margemEsquerda;

            int larguraPreenchida = valor
                    .multiply(BigDecimal.valueOf(larguraMaxima))
                    .divide(
                        maior,
                        0,
                        RoundingMode.HALF_UP
                    )
                    .intValue();

            if (valor.compareTo(BigDecimal.ZERO) > 0) {
                larguraPreenchida = Math.max(
                    4,
                    larguraPreenchida
                );
            }

            // Nome da categoria
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            g2.setColor(ESCURO);

            g2.drawString(
                titulo,
                5,
                centroY + 5
            );

            // Fundo da barra
            g2.setColor(FUNDO_BARRA);

            g2.fillRoundRect(
                inicioX,
                centroY - alturaBarra / 2,
                larguraMaxima,
                alturaBarra,
                10,
                10
            );

            // Barra preenchida
            g2.setColor(cor);

            g2.fillRoundRect(
                inicioX,
                centroY - alturaBarra / 2,
                larguraPreenchida,
                alturaBarra,
                10,
                10
            );

            // Valor monetário em coluna independente
            g2.setColor(ESCURO);
            g2.setFont(new Font("Arial", Font.BOLD, 11));

            String textoValor = formatoMoeda.format(valor);

            int posicaoValor = getWidth() - margemDireita + 8;

            g2.drawString(
                textoValor,
                posicaoValor,
                centroY + 5
            );
        }
    }
}
