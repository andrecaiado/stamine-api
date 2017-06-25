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

import org.andrecaiado.apps.stamine.dao.ServiceCatalogDao;
import org.andrecaiado.apps.stamine.model.ServiceCatalog;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * Root resource (exposed at "servicescatalog" path)
 */
@Path("servicescatalog")
public class ServicesCatalog {

    @GET
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public List<ServiceCatalog> getServicesCatalogList(
    		@QueryParam("categories") List<String> categories) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	List<ServiceCatalog> serviceCatalog = new ArrayList<>();
    	ServiceCatalogDao serviceCatalogDao = new ServiceCatalogDao();
		
		try {
			serviceCatalog = serviceCatalogDao.getServicesCatalog(categories);
			return serviceCatalog;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}

    }
    

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public ServiceCatalog getServiceCatalogById(@PathParam("id") int id) {
    	
    	ServiceCatalog serviceCatalog = new ServiceCatalog();
    	ServiceCatalogDao serviceCatalogDao = new ServiceCatalogDao();
		
		try {
			serviceCatalog = serviceCatalogDao.getServiceCatalogById(id);
			return serviceCatalog;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response addServiceCatalog(
    		@FormParam("category") String category, 
    		@FormParam("designation") String designation,
    		@FormParam("price") String priceStr) {
    	
	    Double price = null;
		try {
			price = Double.parseDouble(priceStr);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		ServiceCatalog serviceCatalog = new ServiceCatalog();
		serviceCatalog.setCategory(category);
		serviceCatalog.setDesignation(designation);
		serviceCatalog.setPrice(price);
		
		ServiceCatalogDao serviceCatalogDao = new ServiceCatalogDao();
		
		try {
			serviceCatalogDao.addServiceCatalog(serviceCatalog);
			return Response.status(Response.Status.NO_CONTENT).entity("Service successfully added to database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response updateServiceCatalog(
    		@FormParam("id") int id,
    		@FormParam("category") String category, 
    		@FormParam("designation") String designation,
    		@FormParam("price") String priceStr) {
    	
    	Double price = null;
		try {
			price = Double.parseDouble(priceStr);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		ServiceCatalogDao serviceCatalogDao = new ServiceCatalogDao();
		
		ServiceCatalog serviceCatalog = serviceCatalogDao.getServiceCatalogById(id);
		serviceCatalog.setCategory(category);
		serviceCatalog.setDesignation(designation);
		serviceCatalog.setPrice(price);
		
		try {
			serviceCatalogDao.updateServiceCatalog(serviceCatalog);
			return Response.status(Response.Status.NO_CONTENT).entity("Service successfully updated to database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
    
    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response deleteServiceCatalogById(@PathParam("id") int id) {

    	ServiceCatalog serviceCatalog = new ServiceCatalog();
    	ServiceCatalogDao serviceCatalogDao = new ServiceCatalogDao();
		
		try {
			serviceCatalog = serviceCatalogDao.getServiceCatalogById(id);
			serviceCatalogDao.deleteServiceCatalog(serviceCatalog);
			return Response.status(Response.Status.NO_CONTENT).entity("Service successfully removed from database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }

}
