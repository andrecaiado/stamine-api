package org.andrecaiado.apps.stamine.dao;

import java.util.List;

import org.hibernate.query.Query;
import org.andrecaiado.apps.stamine.model.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDao {

	public void addClient(Client bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	addClient(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void updateClient(Client bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	updateClient(session,bean); 
        	tx.commit();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}

    }
	
	public void deleteClient(Client bean){
		
        Session session = SessionUtil.getSessionFactory().openSession();        
        Transaction tx = null;
        
        try {
        	tx = session.beginTransaction();
        	deleteClient(session,bean); 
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
	public List<Client> getClients(List<String> status){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Client WHERE status IN :status ORDER BY name ASC");
		query.setParameter("status",status);
        List<Client> clients = query.getResultList();
        session.close();
        return clients;
        
	}
	
	@SuppressWarnings({ "rawtypes" })
	public Client getClientById(int id){
		
		Session session = SessionUtil.getSessionFactory().openSession();
		Query query = session.createQuery("FROM Client WHERE id = (:id)");
		query.setParameter("id",id);
        Client client = (Client) query.getSingleResult();
        session.close();
        return client;
        
	}
	
	private void addClient(Session session, Client bean){
		
        Client client = new Client();
        
        client.setName(bean.getName());
        client.setLocation(bean.getLocation());
        client.setStatus(bean.getStatus());
        client.setNotes(bean.getNotes());       
        
        session.save(client);
        session.flush();
        
    }
	
	private void updateClient(Session session, Client bean){
		
        Client client = new Client();
        
        client.setId(bean.getId());
        client.setName(bean.getName());
        client.setLocation(bean.getLocation());
        client.setStatus(bean.getStatus());
        client.setNotes(bean.getNotes());       
        
        session.update(client);
        
    }
	
	private void deleteClient(Session session, Client bean){
		
        Client client = new Client();
        
        client.setId(bean.getId());
        
        session.delete(client);
        
    }

}
