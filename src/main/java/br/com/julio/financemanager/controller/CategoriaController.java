
package br.com.julio.financemanager.controller;

import java.util.List;

import br.com.julio.financemanager.model.Categoria;
import br.com.julio.financemanager.service.CategoriaService;

public class CategoriaController {

    private final CategoriaService categoriaService = new CategoriaService();

    public void cadastrar(Categoria categoria) {
        categoriaService.cadastrar(categoria);
    }

    public List<Categoria> listarTodas() {
        return categoriaService.listarTodas();
    }

    public void atualizar(Categoria categoria) {
        categoriaService.atualizar(categoria);
    }

    public void excluir(Long id) {
        categoriaService.excluir(id);
    }
}
