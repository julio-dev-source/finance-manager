
package br.com.julio.financemanager.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.hibernate.Session;

import br.com.julio.financemanager.util.HibernateUtil;

public class TelaConfiguracoes extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color AZUL_ESCURO = new Color(25, 35, 55);
    private final Color AZUL = new Color(45, 105, 190);
    private final Color VERDE = new Color(35, 160, 110);
    private final Color FUNDO = new Color(242, 245, 250);
    private final Color TEXTO = new Color(45, 55, 72);
    private final Color CINZA = new Color(125, 135, 150);

    private JLabel statusConexao;
    private JLabel indicadorConexao;
    private JButton botaoTestar;

    public TelaConfiguracoes() {

        setTitle("Finance Manager - Configurações");
        setSize(900, 650);
        setMinimumSize(new Dimension(800, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(FUNDO);

        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarConteudo(), BorderLayout.CENTER);

        atualizarStatusVisual("Não verificado", CINZA);
    }

    private JPanel criarCabecalho() {

        JPanel painel = new JPanel(new GridLayout(2, 1, 0, 5));

        painel.setBackground(FUNDO);
        painel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 15, 25)
        );

        JLabel titulo = new JLabel("Configurações");

        titulo.setFont(new Font("Arial", Font.BOLD, 27));
        titulo.setForeground(AZUL_ESCURO);

        JLabel subtitulo = new JLabel(
            "Gerencie informações e verifique o funcionamento do sistema"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(CINZA);

        painel.add(titulo);
        painel.add(subtitulo);

        return painel;
    }

    private JPanel criarConteudo() {

        JPanel painel = new JPanel(new BorderLayout(15, 15));

        painel.setBackground(FUNDO);
        painel.setBorder(
            BorderFactory.createEmptyBorder(10, 25, 25, 25)
        );

        JPanel cards = new JPanel(new GridLayout(2, 1, 0, 15));
        cards.setBackground(FUNDO);

        cards.add(criarPainelBancoDados());
        cards.add(criarPainelSistema());

        painel.add(cards, BorderLayout.CENTER);

        return painel;
    }

    private JPanel criarPainelBancoDados() {

        JPanel painel = criarCartao();

        painel.setLayout(new BorderLayout(10, 15));

        JLabel titulo = criarTitulo("Banco de dados");

        JLabel descricao = new JLabel(
            "Verifique se o Finance Manager consegue se conectar ao MariaDB."
        );

        descricao.setFont(new Font("Arial", Font.PLAIN, 12));
        descricao.setForeground(CINZA);

        JPanel informacoes = new JPanel(new GridLayout(3, 1, 0, 8));
        informacoes.setBackground(Color.WHITE);

        informacoes.add(criarInformacao("SGBD", "MariaDB"));
        informacoes.add(criarInformacao("Servidor", "localhost"));
        informacoes.add(criarInformacao("Banco de dados", "finance_manager"));

        statusConexao = new JLabel();
        indicadorConexao = new JLabel("●");

        statusConexao.setFont(new Font("Arial", Font.BOLD, 13));
        indicadorConexao.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel status = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 0));
        status.setBackground(Color.WHITE);

        status.add(indicadorConexao);
        status.add(statusConexao);

        botaoTestar = criarBotao("Testar conexão", AZUL);

        botaoTestar.addActionListener(e -> testarConexao());

        JPanel parteInferior = new JPanel(new BorderLayout(10, 5));
        parteInferior.setBackground(Color.WHITE);

        parteInferior.add(status, BorderLayout.WEST);
        parteInferior.add(botaoTestar, BorderLayout.EAST);

        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setBackground(Color.WHITE);

        centro.add(descricao, BorderLayout.NORTH);
        centro.add(informacoes, BorderLayout.CENTER);

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(centro, BorderLayout.CENTER);
        painel.add(parteInferior, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelSistema() {

        JPanel painel = criarCartao();

        painel.setLayout(new BorderLayout(10, 15));

        JLabel titulo = criarTitulo("Informações do sistema");

        JPanel informacoes = new JPanel(new GridLayout(4, 1, 0, 9));
        informacoes.setBackground(Color.WHITE);

        informacoes.add(criarInformacao(
            "Aplicação", "Finance Manager"
        ));

        informacoes.add(criarInformacao(
            "Versão", "1.0.0"
        ));

        informacoes.add(criarInformacao(
            "Linguagem", "Java 21"
        ));

        informacoes.add(criarInformacao(
            "Interface gráfica", "Java Swing"
        ));

        JLabel tecnologias = new JLabel(
            "Tecnologias: Hibernate, Maven e MariaDB"
        );

        tecnologias.setFont(new Font("Arial", Font.PLAIN, 12));
        tecnologias.setForeground(CINZA);

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(informacoes, BorderLayout.CENTER);
        painel.add(tecnologias, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarCartao() {

        JPanel painel = new JPanel();

        painel.setBackground(Color.WHITE);

        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(230, 234, 240)
            ),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        return painel;
    }

    private JLabel criarTitulo(String texto) {

        JLabel titulo = new JLabel(texto);

        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(AZUL_ESCURO);

        return titulo;
    }

    private JPanel criarInformacao(String titulo, String valor) {

        JPanel painel = new JPanel(new BorderLayout());

        painel.setBackground(Color.WHITE);

        JLabel labelTitulo = new JLabel(titulo);
        JLabel labelValor = new JLabel(valor);

        labelTitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        labelTitulo.setForeground(CINZA);

        labelValor.setFont(new Font("Arial", Font.BOLD, 13));
        labelValor.setForeground(TEXTO);
        labelValor.setHorizontalAlignment(SwingConstants.RIGHT);

        painel.add(labelTitulo, BorderLayout.WEST);
        painel.add(labelValor, BorderLayout.EAST);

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

        botao.setPreferredSize(new Dimension(150, 38));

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

    private void testarConexao() {

        botaoTestar.setEnabled(false);
        botaoTestar.setText("Verificando...");

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            session.createNativeQuery(
                "SELECT 1"
            ).getSingleResult();

            atualizarStatusVisual(
                "Conexão estabelecida com sucesso!",
                VERDE
            );

            JOptionPane.showMessageDialog(
                this,
                "O Finance Manager conseguiu se conectar ao MariaDB!",
                "Conexão bem-sucedida",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {

            atualizarStatusVisual(
                "Falha na conexão com o banco de dados.",
                new Color(210, 75, 75)
            );

            JOptionPane.showMessageDialog(
                this,
                "Não foi possível conectar ao banco de dados.\n\n"
                + "Verifique se o MariaDB está funcionando e se as "
                + "configurações de conexão estão corretas.\n\n"
                + "Detalhes: " + e.getMessage(),
                "Erro de conexão",
                JOptionPane.ERROR_MESSAGE
            );

        } finally {

            botaoTestar.setEnabled(true);
            botaoTestar.setText("Testar conexão");
        }
    }

    private void atualizarStatusVisual(String texto, Color cor) {

        statusConexao.setText(texto);
        statusConexao.setForeground(cor);

        indicadorConexao.setForeground(cor);
    }
}
