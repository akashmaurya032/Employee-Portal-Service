package com.akash.employee_management_portal.repository;

import java.util.List;

import com.akash.employee_management_portal.model.Employee;
import com.akash.employee_management_portal.model.Project;

public interface EmployeeDAO {

	boolean addEmployee(Employee e);

	List<Employee> getAllEmployees();

	Employee getEmployeeById(String id);

	Employee getEmployeeByEmail(String email);

	List<Employee> getEmployeesByJoiningDateRange(String start_date, String end_date);

	boolean deleteEmployee(String id);

	boolean updateEmployee(Employee e);

	Project getProjectDetailsById(String id);

	boolean assignProjectToEmployee(String Emp_id, String project_id);

	boolean releaseFromProject(String emp_id);

	List<Employee> getEmployeesOnBench();
}
