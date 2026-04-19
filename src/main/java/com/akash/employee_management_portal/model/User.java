package com.akash.employee_management_portal.model;

public class User {
	
	String emp_id;
	String project_id;
	
	public User(String emp_id, String project_id) {
		super();
		this.emp_id = emp_id;
		this.project_id = project_id;
	}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getProject_id() {
		return project_id;
	}

	public void setProject_id(String project_id) {
		this.project_id = project_id;
	}

	@Override
	public String toString() {
		return "User [emp_id=" + emp_id + ", project_id=" + project_id + "]";
	}
	
	
	
	
}
