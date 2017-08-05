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
	
	@SuppressWarnings({ "rawtypes"})
	public Object getExpensesValuesForDashboardYearly(int year){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT "
				+ "  SUM(CASE WHEN month(date) = 1 THEN total ELSE 0 END) as jan_total "
				+ " ,SUM(CASE WHEN month(date) = 1 and category = 'MEP' THEN total ELSE 0 END) as jan_mep"
				+ " ,SUM(CASE WHEN month(date) = 1 and category = 'CAB' THEN total ELSE 0 END) as jan_cab"
				+ " ,SUM(CASE WHEN month(date) = 1 and category = 'DEP' THEN total ELSE 0 END) as jan_dep"
				
				+ " ,SUM(CASE WHEN month(date) = 2 THEN total ELSE 0 END) as feb_total "
				+ " ,SUM(CASE WHEN month(date) = 2 and category = 'MEP' THEN total ELSE 0 END) as feb_mep"
				+ " ,SUM(CASE WHEN month(date) = 2 and category = 'CAB' THEN total ELSE 0 END) as feb_cab"
				+ " ,SUM(CASE WHEN month(date) = 2 and category = 'DEP' THEN total ELSE 0 END) as feb_dep"
				
				+ " ,SUM(CASE WHEN month(date) = 3 THEN total ELSE 0 END) as mar_total "
				+ " ,SUM(CASE WHEN month(date) = 3 and category = 'MEP' THEN total ELSE 0 END) as feb_mep"
				+ " ,SUM(CASE WHEN month(date) = 3 and category = 'CAB' THEN total ELSE 0 END) as feb_cab"
				+ " ,SUM(CASE WHEN month(date) = 3 and category = 'DEP' THEN total ELSE 0 END) as feb_dep"

				+ " ,SUM(CASE WHEN month(date) = 4 THEN total ELSE 0 END) as abr_total "
				+ " ,SUM(CASE WHEN month(date) = 4 and category = 'MEP' THEN total ELSE 0 END) as abr_mep"
				+ " ,SUM(CASE WHEN month(date) = 4 and category = 'CAB' THEN total ELSE 0 END) as abr_cab"
				+ " ,SUM(CASE WHEN month(date) = 4 and category = 'DEP' THEN total ELSE 0 END) as abr_dep"

				+ " ,SUM(CASE WHEN month(date) = 5 THEN total ELSE 0 END) as may_total "
				+ " ,SUM(CASE WHEN month(date) = 5 and category = 'MEP' THEN total ELSE 0 END) as may_mep"
				+ " ,SUM(CASE WHEN month(date) = 5 and category = 'CAB' THEN total ELSE 0 END) as may_cab"
				+ " ,SUM(CASE WHEN month(date) = 5 and category = 'DEP' THEN total ELSE 0 END) as may_dep"

				+ " ,SUM(CASE WHEN month(date) = 6 THEN total ELSE 0 END) as jun_total "
				+ " ,SUM(CASE WHEN month(date) = 6 and category = 'MEP' THEN total ELSE 0 END) as jun_mep"
				+ " ,SUM(CASE WHEN month(date) = 6 and category = 'CAB' THEN total ELSE 0 END) as jun_cab"
				+ " ,SUM(CASE WHEN month(date) = 6 and category = 'DEP' THEN total ELSE 0 END) as jun_dep"

				+ " ,SUM(CASE WHEN month(date) = 7 THEN total ELSE 0 END) as jul_total "
				+ " ,SUM(CASE WHEN month(date) = 7 and category = 'MEP' THEN total ELSE 0 END) as jul_mep"
				+ " ,SUM(CASE WHEN month(date) = 7 and category = 'CAB' THEN total ELSE 0 END) as jul_cab"
				+ " ,SUM(CASE WHEN month(date) = 7 and category = 'DEP' THEN total ELSE 0 END) as jul_dep"

				+ " ,SUM(CASE WHEN month(date) = 8 THEN total ELSE 0 END) as aug_total "
				+ " ,SUM(CASE WHEN month(date) = 8 and category = 'MEP' THEN total ELSE 0 END) as aug_mep"
				+ " ,SUM(CASE WHEN month(date) = 8 and category = 'CAB' THEN total ELSE 0 END) as aug_cab"
				+ " ,SUM(CASE WHEN month(date) = 8 and category = 'DEP' THEN total ELSE 0 END) as aug_dep"

				+ " ,SUM(CASE WHEN month(date) = 9 THEN total ELSE 0 END) as sep_total "
				+ " ,SUM(CASE WHEN month(date) = 9 and category = 'MEP' THEN total ELSE 0 END) as sep_mep"
				+ " ,SUM(CASE WHEN month(date) = 9 and category = 'CAB' THEN total ELSE 0 END) as sep_cab"
				+ " ,SUM(CASE WHEN month(date) = 9 and category = 'DEP' THEN total ELSE 0 END) as sep_dep"

				+ " ,SUM(CASE WHEN month(date) = 10 THEN total ELSE 0 END) as oct_total "
				+ " ,SUM(CASE WHEN month(date) = 10 and category = 'MEP' THEN total ELSE 0 END) as oct_mep"
				+ " ,SUM(CASE WHEN month(date) = 10 and category = 'CAB' THEN total ELSE 0 END) as oct_cab"
				+ " ,SUM(CASE WHEN month(date) = 10 and category = 'DEP' THEN total ELSE 0 END) as oct_dep"

				+ " ,SUM(CASE WHEN month(date) = 11 THEN total ELSE 0 END) as nov_total "
				+ " ,SUM(CASE WHEN month(date) = 11 and category = 'MEP' THEN total ELSE 0 END) as nov_mep"
				+ " ,SUM(CASE WHEN month(date) = 11 and category = 'CAB' THEN total ELSE 0 END) as nov_cab"
				+ " ,SUM(CASE WHEN month(date) = 11 and category = 'DEP' THEN total ELSE 0 END) as nov_dep"

				+ " ,SUM(CASE WHEN month(date) = 12 THEN total ELSE 0 END) as dec_total "
				+ " ,SUM(CASE WHEN month(date) = 12 and category = 'MEP' THEN total ELSE 0 END) as dec_mep"
				+ " ,SUM(CASE WHEN month(date) = 12 and category = 'CAB' THEN total ELSE 0 END) as dec_cab"
				+ " ,SUM(CASE WHEN month(date) = 12 and category = 'DEP' THEN total ELSE 0 END) as dec_dep"

				+ " ,SUM(total) as total_app"
				+ " FROM Expense WHERE Year(date) = :year");
		query.setParameter("year", year);
		Object values = query.getResultList();
        session.close();
        return values;
	}
	
	@SuppressWarnings({ "rawtypes"})
	public Object getExpensesValuesForDashboardMonthly(int year,int month){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT "
				+ "  SUM(total) as _total "
				+ " ,SUM(CASE WHEN category = 'MEP' THEN total ELSE 0 END) as mep"
				+ " ,SUM(CASE WHEN category = 'CAB' THEN total ELSE 0 END) as cab"
				+ " ,SUM(CASE WHEN category = 'DEP' THEN total ELSE 0 END) as dep"
				
				+ " FROM Expense WHERE Year(date) = :year and Month(date) = :month");
		query.setParameter("year", year);
		query.setParameter("month", month);
		Object values = query.getResultList();
        session.close();
        return values;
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
