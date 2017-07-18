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
