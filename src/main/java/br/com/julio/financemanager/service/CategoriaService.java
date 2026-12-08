
package br.com.julio.financemanager.service;

import java.util.List;

import br.com.julio.financemanager.dao.CategoriaDAO;
import br.com.julio.financemanager.model.Categoria;

public class CategoriaService {

    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    public void cadastrar(Categoria categoria) {

        if (categoria == null || categoria.getNome() == null
                || categoria.getNome().isBlank() || categoria.getTipo() == null) {
            throw new IllegalArgumentException("Dados da categoria inválidos!");
        }

        categoriaDAO.salvar(categoria);
    }

    public List<Categoria> listarTodas() {
        return categoriaDAO.listarTodos();
    }

    public void atualizar(Categoria categoria) {

        if (categoria == null || categoria.getId() == null
                || categoria.getNome() == null || categoria.getNome().isBlank()
                || categoria.getTipo() == null) {
            throw new IllegalArgumentException("Dados da categoria inválidos!");
        }

        categoriaDAO.atualizar(categoria);
    }

    public void excluir(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID da categoria inválido!");
        }

        categoriaDAO.excluir(id);
    }
}
