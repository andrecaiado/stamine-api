package org.andrecaiado.apps.stamine.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="service_catalog")
public class ServiceCatalog {

	@Id
    @Column(name="id")
	private int id;
	
	@Column(name="category")
	private String category;
	
	@Column(name="designation")
	private String designation;
	
	@Column(name="price")
	private Double price;
	
	public ServiceCatalog() {
		// TODO Auto-generated constructor stub
	}

	public ServiceCatalog(int id, String category, String designation, Double price) {
		super();
		this.id = id;
		this.category = category;
		this.designation = designation;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	
}
