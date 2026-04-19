package com.akash.employee_management_portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.akash.employee_management_portal.model.Employee;
import com.akash.employee_management_portal.repository.EmployeeDAO;
import com.akash.employee_management_portal.repository.EmployeeDAOImpl;

@SpringBootApplication
public class Employee_Management_PortalApplication {

	public static void main(String[] args) {
		SpringApplication.run(Employee_Management_PortalApplication.class, args);	
		
	}
	
	
}
