package com.akash.employee_management_portal.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;



@Entity
@Table(name = "contactperson")
public class ContactPerson {

	@Id
	@Column(name = "contact_id")
	String contact_id;
	@Column(name = "name")
	String name;
	@Column(name = "email")
	String email;
	@Column(name = "phone")
	long phone;
	@Column(name = "designation")
	String designation;
	
	@ManyToOne
	@JoinColumn(name = "client_id", referencedColumnName = "client_id")
	Client client;

	public ContactPerson() {
		System.out.println("default const in contact person");
	}
	
	public ContactPerson(String name, String email, long phone, String designation) {
		super();
		//this.contact_id = new ContactIdGenerator().getContactId();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.designation = designation;
	}
	
	public ContactPerson(String name, String email, long phone, String designation, 
			Client client) {
		super();
		//this.contact_id = new ContactIdGenerator().getContactId();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.designation = designation;
		this.client = client;
	}

	public ContactPerson(String contact_id,String name, String email, long phone, String designation,
			Client client) {
		super();
		this.contact_id = contact_id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.designation = designation;
		this.client = client;
	}

	public String getContact_id() {
		return contact_id;
	}

	public void setContact_id(String contact_id) {
		this.contact_id = contact_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	@Override
	public String toString() {
		return "ContactPerson [contact_id=" + contact_id + ", name=" + name + ", email=" + email + ", phone=" + phone
				+ ", designation=" + designation + ", client="+client +"]"; 
	}





}
