
package br.com.julio.financemanager.service;

import java.math.BigDecimal;
import java.util.List;

import br.com.julio.financemanager.dao.MovimentacaoDAO;
import br.com.julio.financemanager.model.Movimentacao;

public class MovimentacaoService {

    private final MovimentacaoDAO movimentacaoDAO = new MovimentacaoDAO();

    public void cadastrar(Movimentacao movimentacao) {

        validar(movimentacao);

        movimentacaoDAO.salvar(movimentacao);
    }

    public List<Movimentacao> listarTodas() {
        return movimentacaoDAO.listarTodas();
    }

    public void atualizar(Movimentacao movimentacao) {

        if (movimentacao == null || movimentacao.getId() == null) {
            throw new IllegalArgumentException("Movimentação inválida!");
        }

        validar(movimentacao);

        movimentacaoDAO.atualizar(movimentacao);
    }

    public void excluir(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID da movimentação inválido!");
        }

        movimentacaoDAO.excluir(id);
    }

    private void validar(Movimentacao movimentacao) {

        if (movimentacao == null) {
            throw new IllegalArgumentException("Movimentação não informada!");
        }

        if (movimentacao.getDescricao() == null
                || movimentacao.getDescricao().isBlank()) {
            throw new IllegalArgumentException("Informe a descrição!");
        }

        if (movimentacao.getValor() == null
                || movimentacao.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero!");
        }

        if (movimentacao.getData() == null) {
            throw new IllegalArgumentException("Informe a data!");
        }

        if (movimentacao.getCategoria() == null
                || movimentacao.getCategoria().getId() == null) {
            throw new IllegalArgumentException("Selecione uma categoria válida!");
        }
    }
}

