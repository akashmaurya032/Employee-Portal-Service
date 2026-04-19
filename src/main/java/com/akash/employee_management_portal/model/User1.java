package com.akash.employee_management_portal.model;

public class User1 {

	String client_id;
	String project_id;
	
	public User1(String client_id, String project_id) {
		super();
		this.client_id = client_id;
		this.project_id = project_id;
	}

	public String getClient_id() {
		return client_id;
	}

	public void setClient_id(String client_id) {
		this.client_id = client_id;
	}

	public String getProject_id() {
		return project_id;
	}

	public void setProject_id(String project_id) {
		this.project_id = project_id;
	}

	@Override
	public String toString() {
		return "User1 [client_id=" + client_id + ", project_id=" + project_id + "]";
	}
	
	
	
	
}
