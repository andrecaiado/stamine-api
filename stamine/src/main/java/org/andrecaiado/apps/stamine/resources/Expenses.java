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
import org.andrecaiado.apps.stamine.dao.ExpenseDao;
import org.andrecaiado.apps.stamine.model.Expense;
import org.joda.time.DateTime;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * Root resource (exposed at "expenses" path)
 */
@Path("expenses")
public class Expenses {

    @GET
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public List<Expense> getExpensesList(
    		@QueryParam("categories") List<String> categories,
    		@QueryParam("startDate") String date1Str,
    		@QueryParam("endDate") String date2Str) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	List<Expense> expenses = new ArrayList<>();
    	ExpenseDao expenseDao = new ExpenseDao();
		
    	String expectedPattern = "dd-MM-yyyy";
	    SimpleDateFormat formatter = new SimpleDateFormat(expectedPattern);
	    Date date1 = null;
	    Date date2 = null;
	    
		try {
			date1 = formatter.parse(date1Str);
			date2 = formatter.parse(date2Str);
			expenses = expenseDao.getExpensesList(categories, date1, date2);
			return expenses;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}

    }
    

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Expense getExpenseById(@PathParam("id") int id) {
    	
    	Expense expense = new Expense();
    	ExpenseDao expenseDao = new ExpenseDao();
		
		try {
			expense = expenseDao.getExpenseById(id);
			return expense;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/years")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public List<Integer> getExpensesYears(
    		@QueryParam("categories") List<String> categories) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	List<Integer> years = new ArrayList<>();
    	ExpenseDao expenseDao = new ExpenseDao();
		
		try {
			years = expenseDao.getExpensesYears(categories);
			return years;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}

    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response addExpense(
    		@FormParam("category") String category, 
    		@FormParam("description") String description,
    		@FormParam("total") String totalStr,
    		@FormParam("date") String dateStr) {
    	
    	//Se tiver um sinal "+", este irá ser subsituido por um espaço (aquando da chamada do webservice)
    	//Vou colocar o sinal "+" novamente
    	dateStr = dateStr.replace(" ", "+");
    	org.joda.time.DateTime dateJT = null;
	    Date date = null;
	    
	    Double total = null;
	    
		try {
			//date = formatter.parse(dateStr);
			dateJT = new DateTime(dateStr); //Converter a data no formato ISO para JodaDateTime
			date = dateJT.toDate(); //Converter a data JodaTime para java date
			total = Double.parseDouble(totalStr);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e1.getMessage()).build();
		}

		Expense expense = new Expense();
		expense.setCategory(category);
		expense.setDescription(description);
		expense.setTotal(total);
		expense.setDate(date);
		
    	ExpenseDao expenseDao = new ExpenseDao();
		
		try {
			expenseDao.addExpense(expense);
			return Response.status(Response.Status.NO_CONTENT).entity("Expense successfully added to database").build();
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
    		@FormParam("category") String category, 
    		@FormParam("description") String description,
    		@FormParam("total") String totalStr,
    		@FormParam("date") String dateStr) {
    	
    	//Se tiver um sinal "+", este irá ser subsituido por um espaço (aquando da chamada do webservice)
    	//Vou colocar o sinal "+" novamente
    	dateStr = dateStr.replace(" ", "+");
    	org.joda.time.DateTime dateJT = null;
	    Date date = null;
	    
	    Double total = null;
	    
	    try {
			//date = formatter.parse(dateStr);
			dateJT = new DateTime(dateStr); //Converter a data no formato ISO para JodaDateTime
			date = dateJT.toDate(); //Converter a data JodaTime para java date
			total = Double.parseDouble(totalStr);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e1.getMessage()).build();
		}
		
    	ExpenseDao expenseDao = new ExpenseDao();
    	
    	Expense expense = expenseDao.getExpenseById(id);
		expense.setCategory(category);
		expense.setDescription(description);
		expense.setTotal(total);
		expense.setDate(date);
		
		try {
			expenseDao.updateExpense(expense);
			return Response.status(Response.Status.NO_CONTENT).entity("Expense successfully updated to database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }
    
    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Response deleteExpenseById(@PathParam("id") int id) {

    	Expense expense = new Expense();
    	ExpenseDao expenseDao = new ExpenseDao();
		
		try {
			expense = expenseDao.getExpenseById(id);
			expenseDao.deleteExpense(expense);
			return Response.status(Response.Status.NO_CONTENT).entity("Expense successfully removed from database").build();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
    	
    }

}
