package org.andrecaiado.apps.stamine.tests;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.andrecaiado.apps.stamine.dao.AppointmentDao;
import org.andrecaiado.apps.stamine.dao.ClientDao;
import org.andrecaiado.apps.stamine.dao.ExpenseDao;
import org.andrecaiado.apps.stamine.model.Appointment;
import org.andrecaiado.apps.stamine.model.Client;
import org.andrecaiado.apps.stamine.model.Expense;

public class GeneralTests {

	public static void main(String[] args) {

		/*
		String expectedPattern = "dd-MM-yyyy";
	    SimpleDateFormat formatter = new SimpleDateFormat(expectedPattern);
	    
	    String date1Str = "01-05-2017";
	    String date2Str = "01-05-2017";
	    Date date1 = null;
	    Date date2 = null;
		try {
			date1 = formatter.parse(date1Str);
			date2 = formatter.parse(date2Str);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		List<String> status = new ArrayList<String>();
		status.add("0");
		status.add("1");
		
		List<String> categories = new ArrayList<String>();
		categories.add("MEP");
		categories.add("CAB");
		categories.add("DEP");
		
		AppointmentDao appointmentDao = new AppointmentDao();
		Double total = appointmentDao.getAppointmentsTotalValue(status, categories, date1, date2);
		long qty = appointmentDao.getAppointmentsQty(status, categories, date1, date2);
		System.out.println(total);
		System.out.println(qty);
		*/
		
		/*for (Appointment next : resultList) {
            System.out.println("next Appointment: " + next.getId() + " - " + next.getClient().getName() + " - " + next.getService().getCategory());
        
		
		Client client = new Client();
    	client.setName("Ambrosio");
    	client.setLocation("London");
    	client.setNotes("Boring");
    	
		ClientDao clientDao = new ClientDao();
		clientDao.addClient(client);
		
		List<Client> clients = new ArrayList<Client>();
		
		//ClientDao clientDao = new ClientDao();
		clients = clientDao.getClients();
		
		for (Client next : clients) {
            System.out.println("next Appointment: " + next.getId() + " - " + next.getName());
        }
        }*/
		
	}

}
