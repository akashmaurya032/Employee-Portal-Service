package com.akash.employee_management_portal.model;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "client")
public class Client {
	@Id
	@Column(name = "client_id")
	String client_id;
	@Column(name = "name")
	String name;
	@Column(name = "relationship_date")
	String relationship_date;
	@Column(name = "email", nullable = false, unique = true)
	String email;
	@Column(name = "password")
	String password;
	@OneToMany(mappedBy = "client")
	Set<Project> projects;
	@OneToMany(mappedBy = "client")
	Set<ContactPerson> contacts;

	public Client() {
		System.out.println("default const in client");
	}
	
	public Client(String name, String relationship_date, String email, String password) {
		super();
		//this.client_id = new ClientIdGenerator().getClientId();
		this.name = name;
		this.relationship_date = relationship_date;
		this.email = email;
		this.password = password;
	}

	public Client(String client_id,String name, String relationship_date, String email, String password) {
		super();
		this.client_id = client_id;
		this.name = name;
		this.relationship_date = relationship_date;
		this.email = email;
	}

	public Client(String client_id, String name, String relationship_date, String email, String password,
			Set<Project> projects, Set<ContactPerson> contacts) {
		super();
		this.client_id = client_id;
		this.name = name;
		this.relationship_date = relationship_date;
		this.email = email;
		this.password = password;
		this.projects = projects;
		this.contacts = contacts;
	}

	public String getClient_id() {
		return client_id;
	}

	public void setClient_id(String client_id) {
		this.client_id = client_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRelationship_date() {
		return relationship_date;
	}

	public void setRelationship_date(String relationship_date) {
		this.relationship_date = relationship_date;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<Project> getProjects() {
		return projects;
	}

	public void setProjects(Set<Project> projects) {
		this.projects = projects;
	}
	
	

	public Set<ContactPerson> getContacts() {
		return contacts;
	}

	public void setContacts(Set<ContactPerson> contacts) {
		this.contacts = contacts;
	}

	@Override
	public String toString() {
		return "Client [client_id=" + client_id + ", name=" + name + ", relationship_date=" + relationship_date
				+ ", email=" + email + ", password=" + password;
	}




}
