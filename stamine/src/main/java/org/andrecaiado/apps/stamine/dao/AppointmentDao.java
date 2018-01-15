package org.andrecaiado.apps.stamine.dao;

import java.util.Date;
import java.util.List;

import org.hibernate.query.Query;
import org.andrecaiado.apps.stamine.model.Appointment;
import org.andrecaiado.apps.stamine.model.Client;
import org.andrecaiado.apps.stamine.model.ServiceCatalog;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AppointmentDao {

	public void addAppointment(Appointment beanApp, Client beanClient, ServiceCatalog beanServCat){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	addAppointment(session,beanApp,beanClient,beanServCat); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void updateAppointment(Appointment beanApp, Client beanClient, ServiceCatalog beanServCat){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	updateAppointment(session,beanApp,beanClient,beanServCat); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void deleteAppointment(Appointment bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	deleteAppointment(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println("Exception error: " + e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<Appointment> getAppointmentsListByDateAsc(List<String> status, List<String> categories, Date date1, Date date2){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Appointment WHERE status IN :status AND id_service IN (SELECT id FROM ServiceCatalog WHERE category IN :categories) AND date(date) >= date(:param1) AND date(date) <= date(:param2) ORDER BY date ASC");
		query.setParameter("status", status);
		query.setParameter("categories",categories);
		query.setParameter("param1",date1);
		query.setParameter("param2",date2);
        List<Appointment> appointments = query.getResultList();
        session.close();
        return appointments;
        
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<Appointment> getAppointmentsListByDateDesc(List<String> status, List<String> categories, Date date1, Date date2){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Appointment WHERE status IN :status AND id_service IN (SELECT id FROM ServiceCatalog WHERE category IN :categories) AND DATE(date) >= DATE(:param1) AND DATE(date) <= DATE(:param2) ORDER BY date DESC");
		query.setParameter("status", status);
		query.setParameter("categories",categories);
		query.setParameter("param1",date1);
		query.setParameter("param2",date2);
        List<Appointment> appointments = query.getResultList();
        session.close();
        return appointments;
        
	}
	
	@SuppressWarnings({ "rawtypes" })
	public long getAppointmentsQty(List<String> status, List<String> categories, Date date1, Date date2){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT COUNT(*) FROM Appointment WHERE status IN :status AND id_service IN (SELECT id FROM ServiceCatalog WHERE category IN :categories) AND DATE(date) >= DATE(:param1) AND DATE(date) <= DATE(:param2)");
		query.setParameter("status", status);
		query.setParameter("categories",categories);
		query.setParameter("param1",date1);
		query.setParameter("param2",date2);
		long qty = (long) query.getSingleResult();
        session.close();
        return qty;
        
	}
	
	@SuppressWarnings({ "rawtypes" })
	public double getAppointmentsTotalValue(List<String> status, List<String> categories, Date date1, Date date2){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT COALESCE(SUM(total),0) FROM Appointment WHERE status IN :status AND id_service IN (SELECT id FROM ServiceCatalog WHERE category IN :categories) AND date(date) >= date(:param1) AND date(date) <= date(:param2) ORDER BY date DESC");
		query.setParameter("status", status);
		query.setParameter("categories",categories);
		query.setParameter("param1",date1);
		query.setParameter("param2",date2);
		Double total = (Double) query.getSingleResult();
        session.close();
        return total;
        
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<Integer> getAppointmentsYears(List<String> status, List<String> categories){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT Year(date) as Year FROM Appointment WHERE status IN :status AND id_service IN (SELECT id FROM ServiceCatalog WHERE category IN :categories) GROUP BY Year(date) ORDER BY Year DESC");
		query.setParameter("status", status);
		query.setParameter("categories",categories);
		List<Integer> appointments = query.getResultList();
        session.close();
        return appointments;
	}
	
	@SuppressWarnings({ "rawtypes"})
	public Object getAppointmentsValuesForDashboardYearly(int year){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT "
				+ "  SUM(CASE WHEN month(date) = 1 THEN total ELSE 0 END) as jan_total "
				+ " ,SUM(CASE WHEN month(date) = 1 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as jan_mep"
				+ " ,SUM(CASE WHEN month(date) = 1 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as jan_cab"
				+ " ,SUM(CASE WHEN month(date) = 1 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as jan_dep"
				
				+ " ,SUM(CASE WHEN month(date) = 2 THEN total ELSE 0 END) as feb_total "
				+ " ,SUM(CASE WHEN month(date) = 2 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as feb_mep"
				+ " ,SUM(CASE WHEN month(date) = 2 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as feb_cab"
				+ " ,SUM(CASE WHEN month(date) = 2 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as feb_dep"
				
				+ " ,SUM(CASE WHEN month(date) = 3 THEN total ELSE 0 END) as mar_total "
				+ " ,SUM(CASE WHEN month(date) = 3 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as feb_mep"
				+ " ,SUM(CASE WHEN month(date) = 3 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as feb_cab"
				+ " ,SUM(CASE WHEN month(date) = 3 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as feb_dep"

				+ " ,SUM(CASE WHEN month(date) = 4 THEN total ELSE 0 END) as abr_total "
				+ " ,SUM(CASE WHEN month(date) = 4 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as abr_mep"
				+ " ,SUM(CASE WHEN month(date) = 4 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as abr_cab"
				+ " ,SUM(CASE WHEN month(date) = 4 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as abr_dep"

				+ " ,SUM(CASE WHEN month(date) = 5 THEN total ELSE 0 END) as may_total "
				+ " ,SUM(CASE WHEN month(date) = 5 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as may_mep"
				+ " ,SUM(CASE WHEN month(date) = 5 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as may_cab"
				+ " ,SUM(CASE WHEN month(date) = 5 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as may_dep"

				+ " ,SUM(CASE WHEN month(date) = 6 THEN total ELSE 0 END) as jun_total "
				+ " ,SUM(CASE WHEN month(date) = 6 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as jun_mep"
				+ " ,SUM(CASE WHEN month(date) = 6 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as jun_cab"
				+ " ,SUM(CASE WHEN month(date) = 6 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as jun_dep"

				+ " ,SUM(CASE WHEN month(date) = 7 THEN total ELSE 0 END) as jul_total "
				+ " ,SUM(CASE WHEN month(date) = 7 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as jul_mep"
				+ " ,SUM(CASE WHEN month(date) = 7 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as jul_cab"
				+ " ,SUM(CASE WHEN month(date) = 7 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as jul_dep"

				+ " ,SUM(CASE WHEN month(date) = 8 THEN total ELSE 0 END) as aug_total "
				+ " ,SUM(CASE WHEN month(date) = 8 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as aug_mep"
				+ " ,SUM(CASE WHEN month(date) = 8 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as aug_cab"
				+ " ,SUM(CASE WHEN month(date) = 8 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as aug_dep"

				+ " ,SUM(CASE WHEN month(date) = 9 THEN total ELSE 0 END) as sep_total "
				+ " ,SUM(CASE WHEN month(date) = 9 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as sep_mep"
				+ " ,SUM(CASE WHEN month(date) = 9 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as sep_cab"
				+ " ,SUM(CASE WHEN month(date) = 9 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as sep_dep"

				+ " ,SUM(CASE WHEN month(date) = 10 THEN total ELSE 0 END) as oct_total "
				+ " ,SUM(CASE WHEN month(date) = 10 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as oct_mep"
				+ " ,SUM(CASE WHEN month(date) = 10 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as oct_cab"
				+ " ,SUM(CASE WHEN month(date) = 10 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as oct_dep"

				+ " ,SUM(CASE WHEN month(date) = 11 THEN total ELSE 0 END) as nov_total "
				+ " ,SUM(CASE WHEN month(date) = 11 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as nov_mep"
				+ " ,SUM(CASE WHEN month(date) = 11 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as nov_cab"
				+ " ,SUM(CASE WHEN month(date) = 11 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as nov_dep"

				+ " ,SUM(CASE WHEN month(date) = 12 THEN total ELSE 0 END) as dec_total "
				+ " ,SUM(CASE WHEN month(date) = 12 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as dec_mep"
				+ " ,SUM(CASE WHEN month(date) = 12 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as dec_cab"
				+ " ,SUM(CASE WHEN month(date) = 12 and id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as dec_dep"

				+ " ,SUM(total) as total_app"
				+ " FROM Appointment WHERE Year(date) = :year AND status = :status");
		query.setParameter("year", year);
		query.setParameter("status", "1");
		Object values = query.getResultList();
        session.close();
        return values;
	}
	
	@SuppressWarnings({ "rawtypes"})
	public Object getAppointmentsValuesForDashboardMonthy(int year, int month){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("SELECT "
				+ "  SUM(total) as total "
				+ " ,SUM(CASE WHEN id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'MEP') THEN total ELSE 0 END) as mep"
				+ " ,SUM(CASE WHEN id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'CAB') THEN total ELSE 0 END) as cab"
				+ " ,SUM(CASE WHEN id_service IN (SELECT id FROM ServiceCatalog WHERE category = 'DEP') THEN total ELSE 0 END) as dep"

				+ " FROM Appointment WHERE Year(date) = :year AND Month(date) = :month AND status = :status");
		query.setParameter("year", year);
		query.setParameter("month", month);
		query.setParameter("status", "1");
		Object values = query.getResultList();
        session.close();
        return values;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<Appointment> getAppointmentsByClient(int id){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Appointment WHERE id_client = :id ORDER BY date DESC");
		query.setParameter("id", id);
        List<Appointment> appointments = query.getResultList();
        session.close();
        return appointments;
        
	}
	
	@SuppressWarnings({ "rawtypes" })
	public Appointment getAppointmentById(int id){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Appointment WHERE id = (:id)");
		query.setParameter("id",id);
		Appointment appointment = (Appointment) query.getSingleResult();
        session.close();
        return appointment;
        
	}
	
	
	private void addAppointment(Session session, Appointment beanApp, Client beanClient, ServiceCatalog beanServCat){
		
		Appointment appointment = new Appointment();
        
		appointment.setClient(beanClient);
		appointment.setService(beanServCat);
		appointment.setDate(beanApp.getDate());
		appointment.setStatus(beanApp.getStatus());
		appointment.setTotal(beanApp.getTotal());
		appointment.setNotes(beanApp.getNotes());
        
        session.save(appointment);
        
    }
	
	private void updateAppointment(Session session, Appointment beanApp, Client beanClient, ServiceCatalog beanServCat){
		
		Appointment appointment = new Appointment();
        
		appointment.setId(beanApp.getId());
        appointment.setClient(beanClient);
		appointment.setService(beanServCat);
		appointment.setDate(beanApp.getDate());
		appointment.setStatus(beanApp.getStatus());
		appointment.setTotal(beanApp.getTotal());
		appointment.setNotes(beanApp.getNotes());
		
        session.update(appointment);
        
    }
	
	private void deleteAppointment(Session session, Appointment bean){
		
		Appointment appointment = new Appointment();
        
		appointment.setId(bean.getId());
        
        session.delete(appointment);
        
    }

}
