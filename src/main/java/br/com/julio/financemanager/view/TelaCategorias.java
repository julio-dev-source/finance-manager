
package br.com.julio.financemanager.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import br.com.julio.financemanager.controller.CategoriaController;
import br.com.julio.financemanager.model.Categoria;
import br.com.julio.financemanager.model.TipoMovimentacao;

public class TelaCategorias extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color AZUL_ESCURO = new Color(25, 35, 55);
    private final Color AZUL = new Color(45, 105, 190);
    private final Color VERDE = new Color(35, 160, 110);
    private final Color VERMELHO = new Color(210, 75, 75);
    private final Color FUNDO = new Color(242, 245, 250);
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color CINZA = new Color(125, 135, 150);

    private final CategoriaController controller =
            new CategoriaController();

    private JTextField campoNome;

    private JComboBox<TipoMovimentacao> campoTipo;

    private JTable tabela;

    private DefaultTableModel modelo;

    private JButton botaoCadastrar;

    private Long categoriaSelecionada = null;

    public TelaCategorias() {

        setTitle("Finance Manager - Categorias");
        setSize(850, 650);
        setMinimumSize(new Dimension(700, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(FUNDO);

        add(criarFormulario(), BorderLayout.NORTH);
        add(criarTabela(), BorderLayout.CENTER);

        carregarCategorias();
    }

    private JPanel criarFormulario() {

        JPanel painel = new JPanel(new BorderLayout(15, 18));

        painel.setBackground(FUNDO);
        painel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 15, 25)
        );

        JLabel titulo = new JLabel("Gerenciar Categorias");

        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(AZUL_ESCURO);

        JLabel subtitulo = new JLabel(
            "Organize suas receitas e despesas por categorias"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(CINZA);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 5));
        cabecalho.setBackground(FUNDO);

        cabecalho.add(titulo);
        cabecalho.add(subtitulo);

        JPanel formulario = new JPanel(new BorderLayout(12, 15));

        formulario.setBackground(Color.WHITE);
        formulario.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 18, 20)
        );

        JPanel campos = new JPanel(new GridLayout(1, 2, 15, 10));
        campos.setBackground(Color.WHITE);

        campoNome = new JTextField();

        campoTipo = new JComboBox<>(
            TipoMovimentacao.values()
        );

        campos.add(criarCampo("Nome da categoria", campoNome));
        campos.add(criarCampo("Tipo de movimentação", campoTipo));

        botaoCadastrar = criarBotao("Cadastrar", AZUL);

        JButton botaoExcluir = criarBotao(
            "Excluir", VERMELHO
        );

        JButton botaoLimpar = criarBotao(
            "Limpar", new Color(105, 115, 130)
        );

        botaoCadastrar.addActionListener(e -> salvarCategoria());
        botaoExcluir.addActionListener(e -> excluirCategoria());
        botaoLimpar.addActionListener(e -> limparCampos());

        JPanel botoes = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        botoes.setBackground(Color.WHITE);

        botoes.add(botaoCadastrar);
        botoes.add(botaoExcluir);
        botoes.add(botaoLimpar);

        JLabel dica = new JLabel(
            "Selecione uma categoria na tabela para editar ou excluir."
        );

        dica.setFont(new Font("Arial", Font.PLAIN, 11));
        dica.setForeground(CINZA);

        JPanel inferior = new JPanel(new BorderLayout(10, 5));
        inferior.setBackground(Color.WHITE);

        inferior.add(botoes, BorderLayout.NORTH);
        inferior.add(dica, BorderLayout.SOUTH);

        formulario.add(campos, BorderLayout.CENTER);
        formulario.add(inferior, BorderLayout.SOUTH);

        painel.add(cabecalho, BorderLayout.NORTH);
        painel.add(formulario, BorderLayout.CENTER);

        return painel;
    }

    private JPanel criarCampo(String titulo, Component campo) {

        JPanel painel = new JPanel(new BorderLayout(0, 7));

        painel.setBackground(Color.WHITE);

        JLabel label = new JLabel(titulo);

        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(TEXTO);

        campo.setPreferredSize(new Dimension(180, 36));

        if (campo instanceof JTextField texto) {

            texto.setFont(new Font("Arial", Font.PLAIN, 13));

            texto.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 233)
                ),
                BorderFactory.createEmptyBorder(5, 9, 5, 9)
            ));
        }

        if (campo instanceof JComboBox<?>) {
            campo.setFont(new Font("Arial", Font.PLAIN, 13));
        }

        painel.add(label, BorderLayout.NORTH);
        painel.add(campo, BorderLayout.CENTER);

        return painel;
    }

    private JPanel criarTabela() {

        JPanel painel = new JPanel(new BorderLayout(0, 15));

        painel.setBackground(Color.WHITE);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, 25, 25, 25),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JLabel titulo = new JLabel("Categorias cadastradas");

        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setForeground(AZUL_ESCURO);

        JLabel subtitulo = new JLabel(
            "Visualize e gerencie todas as suas categorias"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(CINZA);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 5));
        cabecalho.setBackground(Color.WHITE);

        cabecalho.add(titulo);
        cabecalho.add(subtitulo);

        String[] colunas = {
            "ID", "Nome", "Tipo"
        };

        modelo = new DefaultTableModel(colunas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modelo);

        tabela.setRowHeight(38);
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

        cabecalhoTabela.setPreferredSize(new Dimension(0, 42));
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

                if (coluna == 0) {
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                }

                if (coluna == 2 && value != null && !selecionado) {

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

            tabela.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderizador);
        }

        tabela.getColumnModel().getColumn(0).setPreferredWidth(70);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(350);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(180);

        tabela.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                selecionarCategoria();
            }
        });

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

        botao.setPreferredSize(new Dimension(125, 38));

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

    private void carregarCategorias() {

        try {

            List<Categoria> categorias = controller.listarTodas();

            modelo.setRowCount(0);

            for (Categoria categoria : categorias) {

                modelo.addRow(new Object[] {
                    categoria.getId(),
                    categoria.getNome(),
                    categoria.getTipo()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar categorias: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void salvarCategoria() {

        try {

            String nome = campoNome.getText().trim();

            TipoMovimentacao tipo =
                    (TipoMovimentacao) campoTipo.getSelectedItem();

            if (nome.isBlank()) {
                throw new IllegalArgumentException(
                    "Informe o nome da categoria!"
                );
            }

            if (tipo == null) {
                throw new IllegalArgumentException(
                    "Selecione o tipo da categoria!"
                );
            }

            if (categoriaSelecionada == null) {

                Categoria categoria = new Categoria(nome, tipo);

                controller.cadastrar(categoria);

                JOptionPane.showMessageDialog(
                    this,
                    "Categoria cadastrada com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                Categoria categoria = controller.listarTodas()
                    .stream()
                    .filter(c -> c.getId().equals(categoriaSelecionada))
                    .findFirst()
                    .orElseThrow(() ->
                        new IllegalArgumentException(
                            "Categoria não encontrada!"
                        )
                    );

                categoria.setNome(nome);
                categoria.setTipo(tipo);

                controller.atualizar(categoria);

                JOptionPane.showMessageDialog(
                    this,
                    "Categoria atualizada com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

            carregarCategorias();
            limparCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Não foi possível salvar a categoria.\n"
                + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void selecionarCategoria() {

        int linha = tabela.getSelectedRow();

        if (linha >= 0) {

            categoriaSelecionada = Long.parseLong(
                modelo.getValueAt(linha, 0).toString()
            );

            campoNome.setText(
                modelo.getValueAt(linha, 1).toString()
            );

            campoTipo.setSelectedItem(
                TipoMovimentacao.valueOf(
                    modelo.getValueAt(linha, 2).toString()
                )
            );

            botaoCadastrar.setText("Atualizar");
        }
    }

    private void excluirCategoria() {

        if (categoriaSelecionada == null) {

            JOptionPane.showMessageDialog(
                this,
                "Selecione uma categoria para excluir!",
                "Atenção",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente excluir esta categoria?",
            "Confirmar exclusão",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            controller.excluir(categoriaSelecionada);

            JOptionPane.showMessageDialog(
                this,
                "Categoria excluída com sucesso!",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
            );

            carregarCategorias();
            limparCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Não foi possível excluir a categoria.\n"
                + "Verifique se existem movimentações vinculadas.\n\n"
                + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limparCampos() {

        campoNome.setText("");
        campoTipo.setSelectedIndex(0);

        categoriaSelecionada = null;

        tabela.clearSelection();

        botaoCadastrar.setText("Cadastrar");
    }
}
