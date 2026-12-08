
package br.com.julio.financemanager.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import br.com.julio.financemanager.dao.CategoriaDAO;
import br.com.julio.financemanager.dao.MovimentacaoDAO;
import br.com.julio.financemanager.model.Categoria;
import br.com.julio.financemanager.model.Movimentacao;

public class TesteConexao {

    public static void main(String[] args) {

        CategoriaDAO categoriaDAO = new CategoriaDAO();
        MovimentacaoDAO movimentacaoDAO = new MovimentacaoDAO();

        List<Categoria> categorias = categoriaDAO.listarTodos();

        Categoria categoria = categorias.get(0);

        Movimentacao movimentacao = new Movimentacao(
            "Compra no mercado",
            new BigDecimal("150.00"),
            LocalDate.now(),
            categoria
        );

        movimentacaoDAO.salvar(movimentacao);

        HibernateUtil.shutdown();
    }
}
