
package br.com.julio.financemanager.controller;

import java.util.List;

import br.com.julio.financemanager.model.Movimentacao;
import br.com.julio.financemanager.service.MovimentacaoService;

public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService = new MovimentacaoService();

    public void cadastrar(Movimentacao movimentacao) {
        movimentacaoService.cadastrar(movimentacao);
    }

    public List<Movimentacao> listarTodas() {
        return movimentacaoService.listarTodas();
    }

    public void atualizar(Movimentacao movimentacao) {
        movimentacaoService.atualizar(movimentacao);
    }

    public void excluir(Long id) {
        movimentacaoService.excluir(id);
    }
}
