package com.akash.employee_management_portal.model;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name = "project")
public class Project{
	@Id
	@Column(name = "project_id")
	String project_id;
	@Column(name = "project_name")
	String project_name;
	@Column(name = "start_date")
	String start_date;
	@Column(name = "end_date")
	String end_date;
	
	@ManyToOne
	@JoinColumn(name = "client_id", referencedColumnName = "client_id")
	Client client;
	
	@OneToMany(mappedBy = "project")
	Set<Employee> employees;
	
	public Project() {
		System.out.println("default const in project");
	}

	public Project(String project_name, String start_date, String end_date) {
		super();
		this.project_name = project_name;
		this.start_date = start_date;
		this.end_date = end_date;
	}
	public Project(String project_id, String project_name, String start_date, String end_date) {
		super();
		this.project_id = project_id;
		this.project_name = project_name;
		this.start_date = start_date;
		this.end_date = end_date;
	}

	public Project(String project_id, String project_name, String start_date, String end_date, Client client, Set<Employee> employees) {
		super();
		this.project_id = project_id;
		this.project_name = project_name;
		this.start_date = start_date;
		this.end_date = end_date;
		this.client = client;
		this.employees = employees;
	}

	public String getProject_id() {
		return project_id;
	}

	public void setProject_id(String project_id) {
		this.project_id = project_id;
	}

	public String getProject_name() {
		return project_name;
	}

	public void setProject_name(String project_name) {
		this.project_name = project_name;
	}

	public String getStart_date() {
		return start_date;
	}

	public void setStart_date(String start_date) {
		this.start_date = start_date;
	}

	public String getEnd_date() {
		return end_date;
	}

	public void setEnd_date(String end_date) {
		this.end_date = end_date;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public Set<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(Set<Employee> employees) {
		this.employees = employees;
	}

	@Override
	public String toString() {
		return "Project [project_id=" + project_id + ", project_name=" + project_name + ", start_date=" + start_date
				+ ", end_date=" + end_date +"]";
	}
}
