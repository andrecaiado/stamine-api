package org.andrecaiado.apps.stamine.resources;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

import org.andrecaiado.apps.stamine.dao.AppointmentDao;
import org.andrecaiado.apps.stamine.dao.ExpenseDao;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * Root resource (exposed at "dashboard" path)
 */
@Path("dashboard")
public class Dashboard {

    @GET
    @Path("/appointmentstotalvalue")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Double getAppointmentsTotalValue(
    		@QueryParam("status") List<String> status,
    		@QueryParam("categories") List<String> categories,
    		@QueryParam("startDate") String date1Str,
    		@QueryParam("endDate") String date2Str) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	String expectedPattern = "dd-MM-yyyy";
	    SimpleDateFormat formatter = new SimpleDateFormat(expectedPattern);
	    Date date1 = null;
	    Date date2 = null;
	   
		try {
			date1 = formatter.parse(date1Str);
			date2 = formatter.parse(date2Str);
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    	
    	AppointmentDao appointmentDao = new AppointmentDao();
		Double totalvalue = 0.0;
		
		try {
			totalvalue = appointmentDao.getAppointmentsTotalValue(status, categories, date1, date2);
			return totalvalue;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/appointmentsvaluesyearly")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Object getAppointmentsValuesYearly(
    		@QueryParam("year") int year) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	AppointmentDao appointmentDao = new AppointmentDao();
    	Object values;
		
		try {
			values = appointmentDao.getAppointmentsValuesForDashboardYearly(year);
			return values;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/appointmentsvaluesmonthly")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Object getAppointmentsValuesMonthly(
    		@QueryParam("year") int year,
    		@QueryParam("month") int month) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	AppointmentDao appointmentDao = new AppointmentDao();
    	Object values;
		
		try {
			values = appointmentDao.getAppointmentsValuesForDashboardMonthy(year, month);
			return values;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/expensesvaluesyearly")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Object getExpensesValuesYearly(
    		@QueryParam("year") int year) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	ExpenseDao expenseDao = new ExpenseDao();
    	Object values;
		
		try {
			values = expenseDao.getExpensesValuesForDashboardYearly(year);
			return values;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/expensesvaluesmonthly")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Object getExpensesValuesMonthly(
    		@QueryParam("year") int year,
    		@QueryParam("month") int month) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	ExpenseDao expenseDao = new ExpenseDao();
    	Object values;
		
		try {
			values = expenseDao.getExpensesValuesForDashboardMonthly(year,month);
			return values;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }
    
    @GET
    @Path("/expensestotalvalue")
    @Produces(MediaType.APPLICATION_JSON + ";charset=utf-8")
    public Double getExpensesTotalValue(
    		@QueryParam("categories") List<String> categories,
    		@QueryParam("startDate") String date1Str,
    		@QueryParam("endDate") String date2Str) throws JsonGenerationException, JsonMappingException, IOException {
    	
    	String expectedPattern = "dd-MM-yyyy";
	    SimpleDateFormat formatter = new SimpleDateFormat(expectedPattern);
	    Date date1 = null;
	    Date date2 = null;
	   
		try {
			date1 = formatter.parse(date1Str);
			date2 = formatter.parse(date2Str);
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    	
    	ExpenseDao expenseDao = new ExpenseDao();
		Double totalvalue = 0.0;
		
		try {
			totalvalue = expenseDao.getExpensesTotalValue(categories, date1, date2);
			return totalvalue;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
    }

}
