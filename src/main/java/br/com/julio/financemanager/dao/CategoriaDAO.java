package br.com.julio.financemanager.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import br.com.julio.financemanager.model.Categoria;
import br.com.julio.financemanager.util.HibernateUtil;

public class CategoriaDAO {

    public void salvar(Categoria categoria) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(categoria);
            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException("Erro ao cadastrar categoria!", e);
        }
    }

    public List<Categoria> listarTodos() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                "FROM Categoria ORDER BY nome",
                Categoria.class
            ).list();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar categorias!", e);
        }
    }

    public void atualizar(Categoria categoria) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.merge(categoria);
            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException("Erro ao atualizar categoria!", e);
        }
    }

    public void excluir(Long id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Categoria categoria = session.get(Categoria.class, id);

            if (categoria == null) {
                throw new IllegalArgumentException("Categoria não encontrada!");
            }

            session.remove(categoria);
            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException("Erro ao excluir categoria!", e);
        }
    }
}
