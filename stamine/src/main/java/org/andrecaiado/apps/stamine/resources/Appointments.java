package org.andrecaiado.apps.stamine.resources;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.andrecaiado.apps.stamine.dao.AppointmentDao;
import org.andrecaiado.apps.stamine.dao.ClientDao;
import org.andrecaiado.apps.stamine.dao.ServiceCatalogDao;
import org.andrecaiado.apps.stamine.model.Appointment;
import org.andrecaiado.apps.stamine.model.Client;
import org.andrecaiado.apps.stamine.model.ServiceCatalog;
import org.joda.time.DateTime;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * Root resource (exposed at "appointments" path)
 */
@Path("appointments")
public class Appointments {

    @GET
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public List<Appointment> getAppointmentsList(
    		@QueryParam("status") List<String> status,
    		@QueryParam("categories") List<String> categories,
    		@QueryParam("startDate") String date1Str,
    		@QueryParam("endDate") String date2Str,
    		@QueryParam("sortOrder") String sortOrder) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	List<Appointment> appointments = new ArrayList<>();
    	AppointmentDao appointmentDao = new AppointmentDao();
		
    	String expectedPattern = "dd-MM-yyyy";
	    SimpleDateFormat formatter = new SimpleDateFormat(expectedPattern);
	    Date date1 = null;
	    Date date2 = null;
	    
		try {
			
			date1 = formatter.parse(date1Str);
			date2 = formatter.parse(date2Str);
			
			if ( sortOrder.equals("ASC") ) {
				appointments = appointmentDao.getAppointmentsListByDateAsc(status, categories, date1, date2);	
			} else {
				appointments = appointmentDao.getAppointmentsListByDateDesc(status, categories, date1, date2);
			}			
			
			return appointments;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}

    }
    

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Appointment getAppointmentById(@PathParam("id") int id) {
    	
    	Appointment appointment = new Appointment();
    	AppointmentDao appointmentDao = new AppointmentDao();
		
		try {
			appointment = appointmentDao.getAppointmentById(id);
			return appointment;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/client/{id_client}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public List<Appointment> getAppointmentsByClient(@PathParam("id_client") int id) {
    	
    	List<Appointment> appointments = new ArrayList<>();
    	AppointmentDao appointmentDao = new AppointmentDao();
		
		try {
			appointments = appointmentDao.getAppointmentsByClient(id);
			return appointments;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/years")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public List<Integer> getAppointmentsYears(
    		@QueryParam("status") List<String> status,
    		@QueryParam("categories") List<String> categories) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	List<Integer> years = new ArrayList<>();
    	AppointmentDao appointmentDao = new AppointmentDao();
		
		try {
			years = appointmentDao.getAppointmentsYears(status, categories);
			return years;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}

    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response addAppointment(
    		@FormParam("id_client") int id_client, 
    		@FormParam("id_service") int id_service,
    		@FormParam("date") String dateStr,
    		@FormParam("status") String status,
    		@FormParam("total") Double total,
    		@FormParam("notes") String notes) {
    	
    	//Se tiver um sinal "+", este irá ser subsituido por um espaço (aquando da chamada do webservice)
    	//Vou colocar o sinal "+" novamente
    	dateStr = dateStr.replace(" ", "+");
    	
    	org.joda.time.DateTime dateJT = null;
	    Date date = null;
	    //Double total = null;
	    
	    Client client = new Client();
	    ServiceCatalog serviceCatalog = new ServiceCatalog();
	    ClientDao clientDao = new ClientDao();
	    ServiceCatalogDao serviceCatalogDao = new ServiceCatalogDao();
	    
	    Appointment appointment = new Appointment();
	    AppointmentDao appointmentDao = new AppointmentDao();
	    
		try {
			dateJT = new DateTime(dateStr); //Converter a data no formato ISO para JodaDateTime
			date = dateJT.toDate(); //Converter a data JodaTime para java date
			//total = Double.parseDouble(totalStr);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e1.getMessage()).build();
		}
		
		client = clientDao.getClientById(id_client);
		serviceCatalog = serviceCatalogDao.getServiceCatalogById(id_service);
		
		appointment.setDate(date);
		appointment.setStatus(status);
		appointment.setTotal(total);
		appointment.setNotes(notes);

		try {
			appointmentDao.addAppointment(appointment,client,serviceCatalog);	
			return Response.status(Response.Status.NO_CONTENT).entity("Appointment successfully added to database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
    
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response updateExpense(
    		@FormParam("id") int id,
    		@FormParam("id_client") int id_client, 
    		@FormParam("id_service") int id_service,
    		@FormParam("date") String dateStr,
    		@FormParam("status") String status,
    		@FormParam("total") Double total,
    		@FormParam("notes") String notes) {
    	
    	//Se tiver um sinal "+", este irá ser subsituido por um espaço (aquando da chamada do webservice)
    	//Vou colocar o sinal "+" novamente
    	dateStr = dateStr.replace(" ", "+");
    	
    	org.joda.time.DateTime dateJT = null;
	    Date date = null;
	    //Double total = null;
	    
	    Client client = new Client();
	    ServiceCatalog serviceCatalog = new ServiceCatalog();
	    ClientDao clientDao = new ClientDao();
	    ServiceCatalogDao serviceCatalogDao = new ServiceCatalogDao();
	    
	    Appointment appointment = new Appointment();
	    AppointmentDao appointmentDao = new AppointmentDao();
	    
	    try {
			dateJT = new DateTime(dateStr); //Converter a data no formato ISO para JodaDateTime
			date = dateJT.toDate(); //Converter a data JodaTime para java date
			//total = Double.parseDouble(totalStr);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e1.getMessage()).build();
		}
		
		client = clientDao.getClientById(id_client);
		serviceCatalog = serviceCatalogDao.getServiceCatalogById(id_service);
		
		appointment.setId(id);
		appointment.setDate(date);
		appointment.setStatus(status);
		appointment.setTotal(total);
		appointment.setNotes(notes);

		try {
			appointmentDao.updateAppointment(appointment,client,serviceCatalog);	
			return Response.status(Response.Status.NO_CONTENT).entity("Appointment updated added to database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
    
    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response deleteAppointmentById(@PathParam("id") int id) {

    	Appointment appointment = new Appointment();
    	AppointmentDao appointmentDao = new AppointmentDao();
		
		try {
			appointment = appointmentDao.getAppointmentById(id);
			appointmentDao.deleteAppointment(appointment);
			return Response.status(Response.Status.NO_CONTENT).entity("Appointment successfully removed from database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
    	
    }

}
