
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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import br.com.julio.financemanager.controller.CategoriaController;
import br.com.julio.financemanager.controller.MovimentacaoController;
import br.com.julio.financemanager.model.Categoria;
import br.com.julio.financemanager.model.Movimentacao;

public class TelaMovimentacoes extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color AZUL_ESCURO = new Color(25, 35, 55);
    private final Color AZUL = new Color(45, 105, 190);
    private final Color VERDE = new Color(35, 160, 110);
    private final Color VERMELHO = new Color(210, 75, 75);
    private final Color FUNDO = new Color(242, 245, 250);
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color CINZA = new Color(125, 135, 150);

    private final MovimentacaoController movimentacaoController =
            new MovimentacaoController();

    private final CategoriaController categoriaController =
            new CategoriaController();

    private final Runnable atualizarDashboard;

    private JTextField campoDescricao;
    private JTextField campoValor;
    private JTextField campoData;

    private JComboBox<Categoria> campoCategoria;

    private JTextField filtroDataInicial;
    private JTextField filtroDataFinal;

    private JComboBox<Categoria> filtroCategoria;
    private JComboBox<String> filtroTipo;

    private JTable tabela;
    private DefaultTableModel modelo;

    private JButton botaoSalvar;
    private JButton botaoExcluir;

    private Long movimentacaoSelecionada = null;

    private List<Movimentacao> movimentacoesCarregadas =
            new ArrayList<>();

    private final DateTimeFormatter formatoData =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final NumberFormat formatoMoeda =
            NumberFormat.getCurrencyInstance(
                new Locale("pt", "BR")
            );

    public TelaMovimentacoes(Runnable atualizarDashboard) {

        this.atualizarDashboard = atualizarDashboard;

        setTitle("Finance Manager - Movimentações");
        setSize(1050, 760);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(FUNDO);

        add(criarFormulario(), BorderLayout.NORTH);
        add(criarTabela(), BorderLayout.CENTER);

        carregarCategorias();
        carregarMovimentacoes();
    }

    // FORMULÁRIO

    private JPanel criarFormulario() {

        JPanel painel = new JPanel(new BorderLayout(10, 10));

        painel.setBackground(FUNDO);

        painel.setBorder(
            BorderFactory.createEmptyBorder(18, 25, 8, 25)
        );

        // Limita a altura da área superior para liberar espaço à tabela.
        painel.setPreferredSize(new Dimension(0, 310));

        JLabel titulo = new JLabel("Gerenciar Movimentações");

        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(AZUL_ESCURO);

        JLabel subtitulo = new JLabel(
            "Cadastre, edite e acompanhe suas receitas e despesas"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(CINZA);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 3));
        cabecalho.setBackground(FUNDO);

        cabecalho.add(titulo);
        cabecalho.add(subtitulo);

        JPanel formulario = new JPanel(new BorderLayout(10, 8));

        formulario.setBackground(Color.WHITE);

        formulario.setBorder(
            BorderFactory.createEmptyBorder(14, 18, 10, 18)
        );

        JPanel campos = new JPanel(new GridLayout(2, 2, 12, 8));
        campos.setBackground(Color.WHITE);

        campoDescricao = new JTextField();
        campoValor = new JTextField();
        campoData = new JTextField();

        campoData.setText(
            LocalDate.now().format(formatoData)
        );

        campoCategoria = new JComboBox<>();

        campoCategoria.setRenderer(
            criarRenderizadorCategoria(false)
        );

        campos.add(criarCampo("Descrição", campoDescricao));
        campos.add(criarCampo("Valor (R$)", campoValor));
        campos.add(criarCampo("Data (dd/MM/yyyy)", campoData));
        campos.add(criarCampo("Categoria", campoCategoria));

        JPanel painelInferior = new JPanel(new BorderLayout(8, 5));
        painelInferior.setBackground(Color.WHITE);

        botaoSalvar = criarBotao("Cadastrar", AZUL);
        botaoExcluir = criarBotao("Excluir", VERMELHO);

        JButton botaoLimpar = criarBotao(
            "Limpar", new Color(105, 115, 130)
        );

        botaoSalvar.addActionListener(e -> salvarMovimentacao());
        botaoExcluir.addActionListener(e -> excluirMovimentacao());
        botaoLimpar.addActionListener(e -> limparCampos());

        JPanel botoes = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 2)
        );

        botoes.setBackground(Color.WHITE);

        botoes.add(botaoSalvar);
        botoes.add(botaoExcluir);
        botoes.add(botaoLimpar);

        JLabel dica = new JLabel(
            "Selecione uma movimentação na tabela para editar ou excluir."
        );

        dica.setFont(new Font("Arial", Font.PLAIN, 10));
        dica.setForeground(CINZA);

        painelInferior.add(botoes, BorderLayout.NORTH);
        painelInferior.add(dica, BorderLayout.SOUTH);

        formulario.add(campos, BorderLayout.CENTER);
        formulario.add(painelInferior, BorderLayout.SOUTH);

        painel.add(cabecalho, BorderLayout.NORTH);
        painel.add(formulario, BorderLayout.CENTER);

        return painel;
    }

    private JPanel criarCampo(String titulo, Component campo) {

        JPanel painel = new JPanel(new BorderLayout(0, 4));

        painel.setBackground(Color.WHITE);

        JLabel label = new JLabel(titulo);

        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(TEXTO);

        campo.setPreferredSize(new Dimension(150, 30));

        if (campo instanceof JTextField texto) {

            texto.setFont(new Font("Arial", Font.PLAIN, 12));

            texto.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 233)
                ),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
            ));
        }

        if (campo instanceof JComboBox<?>) {
            campo.setFont(new Font("Arial", Font.PLAIN, 12));
        }

        painel.add(label, BorderLayout.NORTH);
        painel.add(campo, BorderLayout.CENTER);

        return painel;
    }

    // TABELA E HISTÓRICO

    private JPanel criarTabela() {

        JPanel painel = new JPanel(new BorderLayout(0, 10));

        painel.setBackground(Color.WHITE);

        painel.setBorder(
            BorderFactory.createEmptyBorder(12, 25, 20, 25)
        );

        JLabel titulo = new JLabel("Histórico de movimentações");

        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setForeground(AZUL_ESCURO);

        JLabel subtitulo = new JLabel(
            "Consulte e filtre suas receitas e despesas"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitulo.setForeground(CINZA);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 3));
        cabecalho.setBackground(Color.WHITE);

        cabecalho.add(titulo);
        cabecalho.add(subtitulo);

        JPanel parteSuperior = new JPanel(new BorderLayout(0, 9));
        parteSuperior.setBackground(Color.WHITE);

        parteSuperior.add(cabecalho, BorderLayout.NORTH);
        parteSuperior.add(criarPainelFiltros(), BorderLayout.CENTER);

        String[] colunas = {
            "ID", "Data", "Descrição",
            "Categoria", "Tipo", "Valor"
        };

        modelo = new DefaultTableModel(colunas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modelo);

        tabela.setRowHeight(32);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setForeground(TEXTO);
        tabela.setBackground(Color.WHITE);
        tabela.setGridColor(new Color(235, 238, 243));
        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);

        tabela.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        tabela.setSelectionBackground(
            new Color(225, 237, 253)
        );

        tabela.setSelectionForeground(TEXTO);
        tabela.setFillsViewportHeight(true);

        JTableHeader cabecalhoTabela = tabela.getTableHeader();

        cabecalhoTabela.setPreferredSize(new Dimension(0, 38));
        cabecalhoTabela.setBackground(
            new Color(239, 243, 249)
        );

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
                    JTable table,
                    Object value,
                    boolean selecionado,
                    boolean foco,
                    int linha,
                    int coluna) {

                super.getTableCellRendererComponent(
                    table, value, selecionado, foco, linha, coluna
                );

                setBorder(
                    BorderFactory.createEmptyBorder(0, 10, 0, 10)
                );

                if (!selecionado) {

                    setBackground(
                        linha % 2 == 0
                            ? Color.WHITE
                            : new Color(249, 250, 252)
                    );

                    setForeground(TEXTO);
                }

                if (coluna == 0 || coluna == 1 || coluna == 4) {
                    setHorizontalAlignment(SwingConstants.CENTER);

                } else if (coluna == 5) {
                    setHorizontalAlignment(SwingConstants.RIGHT);

                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                }

                if (coluna == 4 && value != null && !selecionado) {

                    if (value.toString().equals("RECEITA")) {
                        setForeground(VERDE);

                    } else if (value.toString().equals("DESPESA")) {
                        setForeground(VERMELHO);
                    }
                }

                if (coluna == 5 && value instanceof BigDecimal valor) {
                    setText(formatoMoeda.format(valor));
                }

                return this;
            }
        };

        for (int i = 0; i < tabela.getColumnCount(); i++) {

            tabela.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderizador);
        }

        tabela.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(220);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(150);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(5).setPreferredWidth(130);

        tabela.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                selecionarMovimentacao();
            }
        });

        JScrollPane scroll = new JScrollPane(tabela);

        scroll.setBorder(
            BorderFactory.createLineBorder(
                new Color(230, 234, 240)
            )
        );

        scroll.getViewport().setBackground(Color.WHITE);

        painel.add(parteSuperior, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);

        return painel;
    }

    // FILTROS

    private JPanel criarPainelFiltros() {

        JPanel painel = new JPanel(new GridLayout(1, 6, 8, 0));

        painel.setBackground(new Color(247, 249, 252));

        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 234, 240)),
            BorderFactory.createEmptyBorder(8, 9, 8, 9)
        ));

        filtroDataInicial = new JTextField();
        filtroDataFinal = new JTextField();

        filtroCategoria = new JComboBox<>();
        filtroCategoria.setRenderer(criarRenderizadorCategoria(true));

        filtroTipo = new JComboBox<>(new String[] {
            "Todos os tipos",
            "RECEITA",
            "DESPESA"
        });

        painel.add(criarCampoFiltro("Data inicial", filtroDataInicial));
        painel.add(criarCampoFiltro("Data final", filtroDataFinal));
        painel.add(criarCampoFiltro("Categoria", filtroCategoria));
        painel.add(criarCampoFiltro("Tipo", filtroTipo));

        JButton botaoFiltrar = criarBotao("Filtrar", AZUL);

        JButton botaoLimparFiltros = criarBotao(
            "Limpar filtros", new Color(105, 115, 130)
        );

        botaoFiltrar.setPreferredSize(new Dimension(105, 32));
        botaoLimparFiltros.setPreferredSize(new Dimension(105, 32));

        botaoFiltrar.addActionListener(e -> aplicarFiltros());
        botaoLimparFiltros.addActionListener(e -> limparFiltros());

        painel.add(botaoFiltrar);
        painel.add(botaoLimparFiltros);

        return painel;
    }

    private JPanel criarCampoFiltro(String titulo, Component campo) {

        JPanel painel = new JPanel(new BorderLayout(0, 4));

        painel.setBackground(new Color(247, 249, 252));

        JLabel label = new JLabel(titulo);

        label.setFont(new Font("Arial", Font.BOLD, 10));
        label.setForeground(TEXTO);

        campo.setPreferredSize(new Dimension(120, 30));

        if (campo instanceof JTextField texto) {

            texto.setFont(new Font("Arial", Font.PLAIN, 12));

            texto.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 233)
                ),
                BorderFactory.createEmptyBorder(3, 7, 3, 7)
            ));
        }

        if (campo instanceof JComboBox<?>) {
            campo.setFont(new Font("Arial", Font.PLAIN, 11));
        }

        painel.add(label, BorderLayout.NORTH);
        painel.add(campo, BorderLayout.CENTER);

        return painel;
    }

    private ListCellRenderer<Object> criarRenderizadorCategoria(boolean filtro) {

        return new DefaultListCellRenderer() {

            private static final long serialVersionUID = 1L;

            @Override
            public Component getListCellRendererComponent(
                    javax.swing.JList<?> lista,
                    Object valor,
                    int indice,
                    boolean selecionado,
                    boolean foco) {

                super.getListCellRendererComponent(
                    lista, valor, indice, selecionado, foco
                );

                if (valor instanceof Categoria categoria) {

                    setText(
                        categoria.getNome() + " - "
                        + categoria.getTipo()
                    );

                } else if (filtro) {

                    setText("Todas as categorias");

                } else {

                    setText("Selecione uma categoria");
                }

                return this;
            }
        };
    }

    // BOTÕES

    private JButton criarBotao(String texto, Color cor) {

        JButton botao = new JButton(texto);

        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 12));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);

        botao.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        botao.setPreferredSize(new Dimension(125, 36));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                botao.setBackground(cor.darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                botao.setBackground(cor);
            }
        });

        return botao;
    }

    // CARREGAMENTO DE DADOS

    private void carregarCategorias() {

        try {

            List<Categoria> categorias =
                    categoriaController.listarTodas();

            campoCategoria.removeAllItems();
            filtroCategoria.removeAllItems();

            filtroCategoria.addItem(null);

            for (Categoria categoria : categorias) {

                campoCategoria.addItem(categoria);
                filtroCategoria.addItem(categoria);
            }

            filtroCategoria.setSelectedItem(null);
            filtroTipo.setSelectedIndex(0);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar categorias: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void carregarMovimentacoes() {

        try {

            movimentacoesCarregadas =
                    new ArrayList<>(movimentacaoController.listarTodas());

            movimentacoesCarregadas.sort(
                Comparator.comparing(
                    Movimentacao::getData,
                    Comparator.nullsLast(Comparator.reverseOrder())
                )
            );

            aplicarFiltrosNaTabela();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar movimentações: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // APLICAÇÃO DOS FILTROS

    private void aplicarFiltros() {

        try {

            String dataInicialTexto =
                    filtroDataInicial.getText().trim();

            String dataFinalTexto =
                    filtroDataFinal.getText().trim();

            LocalDate dataInicial = null;
            LocalDate dataFinal = null;

            if (!dataInicialTexto.isEmpty()) {

                dataInicial = LocalDate.parse(
                    dataInicialTexto, formatoData
                );
            }

            if (!dataFinalTexto.isEmpty()) {

                dataFinal = LocalDate.parse(
                    dataFinalTexto, formatoData
                );
            }

            if (dataInicial != null && dataFinal != null
                    && dataInicial.isAfter(dataFinal)) {

                JOptionPane.showMessageDialog(
                    this,
                    "A data inicial não pode ser posterior à data final!",
                    "Período inválido",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            aplicarFiltrosNaTabela();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Informe as datas corretamente no formato dd/MM/yyyy.\n"
                + "Exemplo: 01/12/2026",
                "Data inválida",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void aplicarFiltrosNaTabela() {

        LocalDate dataInicial = null;
        LocalDate dataFinal = null;

        try {

            if (!filtroDataInicial.getText().trim().isEmpty()) {

                dataInicial = LocalDate.parse(
                    filtroDataInicial.getText().trim(),
                    formatoData
                );
            }

            if (!filtroDataFinal.getText().trim().isEmpty()) {

                dataFinal = LocalDate.parse(
                    filtroDataFinal.getText().trim(),
                    formatoData
                );
            }

        } catch (Exception e) {
            return;
        }

        Categoria categoriaSelecionada =
                (Categoria) filtroCategoria.getSelectedItem();

        String tipoSelecionado =
                (String) filtroTipo.getSelectedItem();

        modelo.setRowCount(0);

        for (Movimentacao movimentacao : movimentacoesCarregadas) {

            LocalDate data = movimentacao.getData();

            if (dataInicial != null && data.isBefore(dataInicial)) {
                continue;
            }

            if (dataFinal != null && data.isAfter(dataFinal)) {
                continue;
            }

            if (categoriaSelecionada != null
                    && !movimentacao.getCategoria().getId()
                    .equals(categoriaSelecionada.getId())) {

                continue;
            }

            if (tipoSelecionado != null
                    && !tipoSelecionado.equals("Todos os tipos")
                    && !movimentacao.getCategoria().getTipo()
                    .toString().equals(tipoSelecionado)) {

                continue;
            }

            modelo.addRow(new Object[] {
                movimentacao.getId(),
                movimentacao.getData().format(formatoData),
                movimentacao.getDescricao(),
                movimentacao.getCategoria().getNome(),
                movimentacao.getCategoria().getTipo(),
                movimentacao.getValor()
            });
        }
    }

    private void limparFiltros() {

        filtroDataInicial.setText("");
        filtroDataFinal.setText("");

        filtroCategoria.setSelectedIndex(0);
        filtroTipo.setSelectedIndex(0);

        aplicarFiltrosNaTabela();
    }

    // CADASTRO E EDIÇÃO

    private void salvarMovimentacao() {

        try {

            String descricao = campoDescricao.getText().trim();

            String valorTexto = campoValor.getText()
                    .trim()
                    .replace(",", ".");

            if (descricao.isBlank()) {

                throw new IllegalArgumentException(
                    "Informe a descrição da movimentação!"
                );
            }

            if (valorTexto.isBlank()) {

                throw new IllegalArgumentException(
                    "Informe o valor da movimentação!"
                );
            }

            BigDecimal valor = new BigDecimal(valorTexto);

            LocalDate data = LocalDate.parse(
                campoData.getText().trim(),
                formatoData
            );

            Categoria categoria =
                    (Categoria) campoCategoria.getSelectedItem();

            if (categoria == null) {

                throw new IllegalArgumentException(
                    "Cadastre uma categoria antes de continuar!"
                );
            }

            if (movimentacaoSelecionada == null) {

                Movimentacao movimentacao = new Movimentacao(
                    descricao, valor, data, categoria
                );

                movimentacaoController.cadastrar(movimentacao);

                JOptionPane.showMessageDialog(
                    this,
                    "Movimentação cadastrada com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                Movimentacao movimentacao =
                        movimentacaoController.listarTodas()
                        .stream()
                        .filter(m -> m.getId().equals(
                            movimentacaoSelecionada
                        ))
                        .findFirst()
                        .orElseThrow(() ->
                            new IllegalArgumentException(
                                "Movimentação não encontrada!"
                            )
                        );

                movimentacao.setDescricao(descricao);
                movimentacao.setValor(valor);
                movimentacao.setData(data);
                movimentacao.setCategoria(categoria);

                movimentacaoController.atualizar(movimentacao);

                JOptionPane.showMessageDialog(
                    this,
                    "Movimentação atualizada com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

            carregarMovimentacoes();
            limparCampos();
            notificarDashboard();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Informe um valor válido. Exemplo: 150,00",
                "Valor inválido",
                JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Não foi possível salvar a movimentação.\n"
                + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // SELEÇÃO NA TABELA

    private void selecionarMovimentacao() {

        int linha = tabela.getSelectedRow();

        if (linha >= 0) {

            movimentacaoSelecionada = Long.parseLong(
                modelo.getValueAt(linha, 0).toString()
            );

            campoData.setText(
                modelo.getValueAt(linha, 1).toString()
            );

            campoDescricao.setText(
                modelo.getValueAt(linha, 2).toString()
            );

            String nomeCategoria =
                    modelo.getValueAt(linha, 3).toString();

            String tipoCategoria =
                    modelo.getValueAt(linha, 4).toString();

            for (int i = 0; i < campoCategoria.getItemCount(); i++) {

                Categoria categoria = campoCategoria.getItemAt(i);

                if (categoria.getNome().equals(nomeCategoria)
                        && categoria.getTipo().toString()
                        .equals(tipoCategoria)) {

                    campoCategoria.setSelectedIndex(i);
                    break;
                }
            }

            BigDecimal valor =
                    (BigDecimal) modelo.getValueAt(linha, 5);

            campoValor.setText(valor.toPlainString());

            botaoSalvar.setText("Atualizar");
        }
    }

    // EXCLUSÃO

    private void excluirMovimentacao() {

        if (movimentacaoSelecionada == null) {

            JOptionPane.showMessageDialog(
                this,
                "Selecione uma movimentação para excluir!",
                "Atenção",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente excluir esta movimentação?",
            "Confirmar exclusão",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            movimentacaoController.excluir(
                movimentacaoSelecionada
            );

            JOptionPane.showMessageDialog(
                this,
                "Movimentação excluída com sucesso!",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
            );

            carregarMovimentacoes();
            limparCampos();
            notificarDashboard();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao excluir movimentação: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // LIMPEZA DO FORMULÁRIO

    private void limparCampos() {

        campoDescricao.setText("");
        campoValor.setText("");

        campoData.setText(
            LocalDate.now().format(formatoData)
        );

        if (campoCategoria.getItemCount() > 0) {
            campoCategoria.setSelectedIndex(0);
        }

        movimentacaoSelecionada = null;

        tabela.clearSelection();

        botaoSalvar.setText("Cadastrar");
    }

    private void notificarDashboard() {

        if (atualizarDashboard != null) {
            atualizarDashboard.run();
        }
    }
}
