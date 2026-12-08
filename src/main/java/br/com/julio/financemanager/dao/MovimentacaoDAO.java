package br.com.julio.financemanager.dao;

import java.util.List;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import br.com.julio.financemanager.model.Movimentacao;
import br.com.julio.financemanager.util.HibernateUtil;

public class MovimentacaoDAO {

    public void salvar(Movimentacao movimentacao) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(movimentacao);

            transaction.commit();

            System.out.println("Movimentação cadastrada com sucesso!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
    
    public List<Movimentacao> listarTodas() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Movimentacao> query = session.createQuery(
                "SELECT m FROM Movimentacao m JOIN FETCH m.categoria",
                Movimentacao.class
            );

            return query.list();

        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public void atualizar(Movimentacao movimentacao) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(movimentacao);

            transaction.commit();

            System.out.println("Movimentação atualizada com sucesso!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
    
    public void excluir(Long id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Movimentacao movimentacao = session.get(Movimentacao.class, id);

            if (movimentacao != null) {
                session.remove(movimentacao);
                System.out.println("Movimentação excluída com sucesso!");
            } else {
                System.out.println("Movimentação não encontrada!");
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
    
    
    
    
}
