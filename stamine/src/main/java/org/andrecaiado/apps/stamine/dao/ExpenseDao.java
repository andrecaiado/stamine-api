package org.andrecaiado.apps.stamine.dao;

import java.util.Date;
import java.util.List;

import org.hibernate.query.Query;
import org.andrecaiado.apps.stamine.model.Expense;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ExpenseDao {

	public void addExpense(Expense bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	addExpense(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void updateExpense(Expense bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	updateExpense(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void deleteExpense(Expense bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	deleteExpense(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	@SuppressWarnings({ "rawtypes" })
	public Expense getExpenseById(int id){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Expense WHERE id = (:id)");
		query.setParameter("id",id);
        Expense expense = (Expense) query.getSingleResult();
        session.close();
        return expense;
        
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<Expense> getExpensesList(List<String> categories, Date date1, Date date2){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Expense WHERE category IN :categories AND date >=:param1 AND date <= :param2 ORDER BY date DESC ");
		query.setParameter("categories",categories);
		query.setParameter("param1",date1);
		query.setParameter("param2",date2);
        List<Expense> clients = query.getResultList();
        session.close();
        return clients;
        
	}
	
	@SuppressWarnings({ "rawtypes" })
	public Double getExpensesTotalValue(List<String> categories, Date date1, Date date2){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT SUM(total) FROM Expense WHERE date >=:param1 AND date <= :param2 AND category IN (:categories) ");
		query.setParameter("param1",date1);
		query.setParameter("param2",date2);
		query.setParameter("categories",categories);
		
        Double total = (Double) query.getSingleResult();
        session.close();
        return total;
        
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<Integer> getExpensesYears(List<String> categories){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT Year(date) as Year FROM Expense WHERE category IN :categories GROUP BY Year(date) ORDER BY Year DESC");
		query.setParameter("categories",categories);
		List<Integer> appointments = query.getResultList();
        session.close();
        return appointments;
	}
	
	private void addExpense(Session session, Expense bean){
		
		Expense expense = new Expense();
        
		expense.setCategory(bean.getCategory());
		expense.setDescription(bean.getDescription());
		expense.setTotal(bean.getTotal());
		expense.setDate(bean.getDate());       
        
        session.save(expense);
        
    }
	
	private void updateExpense(Session session, Expense bean){
		
		Expense expense = new Expense();
        
		expense.setId(bean.getId());
		expense.setCategory(bean.getCategory());
		expense.setDescription(bean.getDescription());
		expense.setTotal(bean.getTotal());
		expense.setDate(bean.getDate());
        
        session.update(expense);
        
    }
	
	private void deleteExpense(Session session, Expense bean){
		
		Expense expense = new Expense();
        
		expense.setId(bean.getId());
        
        session.delete(expense);
        
    }

}
