package org.andrecaiado.apps.stamine.dao;

import java.util.List;

import org.hibernate.query.Query;
import org.andrecaiado.apps.stamine.model.ServiceCatalog;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ServiceCatalogDao {

	public void addServiceCatalog(ServiceCatalog bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	addServiceCatalog(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void updateServiceCatalog(ServiceCatalog bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	updateServiceCatalog(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void deleteServiceCatalog(ServiceCatalog bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	deleteServiceCatalog(session,bean); 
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
	public ServiceCatalog getServiceCatalogById(int id){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM ServiceCatalog WHERE id = (:id)");
		query.setParameter("id",id);
		ServiceCatalog serviceCatalog = (ServiceCatalog) query.getSingleResult();
        session.close();
        return serviceCatalog;
        
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<ServiceCatalog> getServicesCatalog(List<String> categories){

		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM ServiceCatalog WHERE category IN :categories ORDER BY designation ASC");
		query.setParameter("categories",categories);
        List<ServiceCatalog> servicesCatalog = query.getResultList();
        session.close();
        return servicesCatalog;
        
	}
	
	private void addServiceCatalog(Session session, ServiceCatalog bean){
		
		ServiceCatalog serviceCatalog = new ServiceCatalog();
        
		serviceCatalog.setCategory(bean.getCategory());
		serviceCatalog.setDesignation(bean.getDesignation());
		serviceCatalog.setPrice(bean.getPrice());       
        
        session.save(serviceCatalog);
        
    }
	
	private void updateServiceCatalog(Session session, ServiceCatalog bean){
		
		ServiceCatalog serviceCatalog = new ServiceCatalog();
        
		serviceCatalog.setId(bean.getId());
        serviceCatalog.setCategory(bean.getCategory());
		serviceCatalog.setDesignation(bean.getDesignation());
		serviceCatalog.setPrice(bean.getPrice());          
        
        session.update(serviceCatalog);
        
    }
	
	private void deleteServiceCatalog(Session session, ServiceCatalog bean){
		
		ServiceCatalog serviceCatalog = new ServiceCatalog();
        
		serviceCatalog.setId(bean.getId());
        
        session.delete(serviceCatalog);
        
    }

}
