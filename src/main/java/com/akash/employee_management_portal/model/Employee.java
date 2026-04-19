package com.akash.employee_management_portal.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "employee")
public class Employee {
	@Id
	@Column(name = "emp_id")
	String emp_id;
	@Column(name = "name")
	String name;
	@Column(name = "dept")
	String dept;
	@Column(name = "email", unique = true, nullable = false)
	String email;
	@Column(name = "phone") 
	long phone;
	@Column(name = "joining_date")
	String joining_date;
	
	@ManyToOne
	@JoinColumn(name = "project_id", referencedColumnName = "project_id")
	Project project;
	
	@Column(name = "password")
	String password;
	
	public Employee() {
		System.out.println("default const in Employee");
	}

	public Employee(String name, String dept, String email, long phone, String joining_date, String password) {
		this.name = name;
		this.dept = dept;
		this.email = email;
		this.phone = phone;
		this.joining_date = joining_date;
		this.password = password;
	}

	public Employee(String emp_id,String name, String dept, String email, long phone, String joining_date, Project project) {
		this.emp_id = emp_id;
		this.name = name;
		this.dept = dept;
		this.email = email;
		this.phone = phone;
		this.joining_date = joining_date;
		this.project = project;
	}
	
	


	public Employee(String emp_id, String name, String dept, String email, long phone, String joining_date,
			Project project, String password) {
		super();
		this.emp_id = emp_id;
		this.name = name;
		this.dept = dept;
		this.email = email;
		this.phone = phone;
		this.joining_date = joining_date;
		this.project = project;
		this.password = password;
	}

	public String getEmp_id() {
		return emp_id;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public String getEmail() {
		return email;
	}


	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public String getJoining_date() {
		return joining_date;
	}

	public void setJoining_date(String joining_date) {
		this.joining_date = joining_date;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	
	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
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

	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", name=" + name + ", dept=" + dept + ", email=" + email + ", phone="
				+ phone + ", joining_date=" + joining_date + ", project=" + project + ", password=" + password + "]";
	}
	
}
