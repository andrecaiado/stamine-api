package org.andrecaiado.apps.stamine.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="appointment")
public class Appointment {

	@Id
    @Column(name="id")
	private int id;
	
	@ManyToOne
	@JoinColumn(name="id_client")
    private Client client;
	
	@ManyToOne
	@JoinColumn(name="id_service")
    private ServiceCatalog service;
	
	@Column(name="date")
	private Date date;
	
    @Column(name="status")
	private String status;
	
	@Column(name="total")
	private Double total;
	
	@Column(name="notes")
	private String notes;
	
	public Appointment() {
		// TODO Auto-generated constructor stub
	}

	public Appointment(int id, Client client, ServiceCatalog service, Date date, String status, Double total,
			String notes) {
		super();
		this.id = id;
		this.client = client;
		this.service = service;
		this.date = date;
		this.status = status;
		this.total = total;
		this.notes = notes;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public ServiceCatalog getService() {
		return service;
	}

	public void setService(ServiceCatalog service) {
		this.service = service;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}
	
}
