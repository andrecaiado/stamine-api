package org.andrecaiado.apps.stamine.resources;

import java.io.IOException;
import java.util.ArrayList;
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

import org.andrecaiado.apps.stamine.dao.ClientDao;
import org.andrecaiado.apps.stamine.model.Client;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * Root resource (exposed at "clients" path)
 */
@Path("clients")
public class Clients {

    @GET
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public List<Client> getAllClients(
    		@QueryParam("status") List<String> status) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	List<Client> clients = new ArrayList<>();
    	
		ClientDao clientDao = new ClientDao();
		
		try {
			clients = clientDao.getClients(status);
			return clients;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}

    }
    

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Client getClientById(@PathParam("id") int id) {
    	
    	Client client = new Client();
		ClientDao clientDao = new ClientDao();
		
		try {
			client = clientDao.getClientById(id);
			return client;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response addClient(
    		@FormParam("name") String name, 
    		@FormParam("location") String location,
    		@FormParam("status") String status,
    		@FormParam("notes") String notes) {
		Client client = new Client();
		client.setName(name);
		client.setLocation(location);
		client.setStatus(status);
		client.setNotes(notes);
		
		ClientDao clientDao = new ClientDao();
		
		try {
			clientDao.addClient(client);
			return Response.status(Response.Status.NO_CONTENT).entity("Client successfully added to database.").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response updateClient(
    		@FormParam("id") int id,
    		@FormParam("name") String name, 
    		@FormParam("location") String location,
    		@FormParam("status") String status,
    		@FormParam("notes") String notes) {
    	
    	ClientDao clientDao = new ClientDao();
    	
    	Client client = clientDao.getClientById(id);
    	client.setName(name);
		client.setLocation(location);
		client.setStatus(status);
		client.setNotes(notes);
		
		try {
			clientDao.updateClient(client);
			return Response.status(Response.Status.NO_CONTENT).entity("Client successfully updated to database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
    
    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response deleteClientById(@PathParam("id") int id) {
    	
    	Client client = new Client();
		ClientDao clientDao = new ClientDao();
		
		try {
			client = clientDao.getClientById(id);
			clientDao.deleteClient(client);
			return Response.status(Response.Status.NO_CONTENT).entity("Client successfully removed from database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
	
}
