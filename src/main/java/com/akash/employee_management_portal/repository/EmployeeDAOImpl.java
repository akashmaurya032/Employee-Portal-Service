package com.akash.employee_management_portal.repository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.akash.employee_management_portal.model.Client;
import com.akash.employee_management_portal.model.Employee;
import com.akash.employee_management_portal.model.Project;

@Repository(value = "edao")
@Transactional
public class EmployeeDAOImpl implements EmployeeDAO{


	@PersistenceContext
	EntityManager entityManager;

 	
	@Override
	public boolean addEmployee(Employee e) {
		e.setEmp_id(getEmployeeId());
		e.setPassword(new BCryptPasswordEncoder(12).encode(e.getPassword()));
		System.out.println(e);
		try {
		entityManager.persist(e);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		List<Employee> list=entityManager.createQuery("from Employee emp",Employee.class).getResultList();
		List<Employee> nlist = new ArrayList<Employee>();
		for(Employee e : list) {
			Project p = e.getProject();
			Project tp = null;
			if(p != null)
				tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date());
			Employee emp = new Employee(e.getEmp_id(), e.getName(), e.getDept(), e.getEmail(), e.getPhone(), e.getJoining_date(), tp, e.getPassword());
			nlist.add(emp);
		}
		return nlist;
	}

	@Override
	public Employee getEmployeeById(String id) {
		Employee e = entityManager.find(Employee.class, id);
		Project p = e.getProject();
		Project tp = null;
		if(p != null)
			tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date());
		Employee emp = new Employee(e.getEmp_id(), e.getName(), e.getDept(), e.getEmail(), e.getPhone(), e.getJoining_date(), tp, e.getPassword());
		
		return emp;
	}

	@Override
	public Employee getEmployeeByEmail(String email) {
		Employee e=entityManager.createQuery("from Employee emp where emp.email = '"+email+"'", Employee.class).getSingleResult();
		Project p = e.getProject();
		Project tp = null;
		if(p != null)
			tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date());
		Employee emp = new Employee(e.getEmp_id(), e.getName(), e.getDept(), e.getEmail(), e.getPhone(), e.getJoining_date(), tp, e.getPassword());
		
		return emp;
	}

	@Override
	public List<Employee> getEmployeesByJoiningDateRange(String start_date, String end_date) {
		List<Employee> list=entityManager.createQuery("from Employee emp where emp.joining_date >= '"+start_date+"' and emp.joining_date <= '"+end_date+"'",Employee.class).getResultList();
		List<Employee> nlist = new ArrayList<Employee>();
		for(Employee e : list) {
			Project p = e.getProject();
			Project tp = null;
			if(p != null)
				tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date());
			Employee emp = new Employee(e.getEmp_id(), e.getName(), e.getDept(), e.getEmail(), e.getPhone(), e.getJoining_date(), tp, e.getPassword());
			nlist.add(emp);
		}
		return nlist;
	}

	@Override
	public boolean deleteEmployee(String id) {
		Employee emp=entityManager.find(Employee.class, id);
		if(emp != null)
		{
			entityManager.remove(emp);
			return true;
		}
		return false;
	}

	@Override
	public boolean updateEmployee(Employee e) {
		Employee emp = entityManager.find(Employee.class, e.getEmp_id());
		if(emp == null)
			return false;
		if(e.getDept() != null)
			emp.setDept(e.getDept());
		
		if(e.getEmail() != null)
			emp.setEmail(e.getEmail());
		
		if(e.getName() != null)
			emp.setName(e.getName());
		
		if(e.getPassword() != null)
			emp.setPassword(new BCryptPasswordEncoder(12).encode(e.getPassword()));
		
		if(e.getPhone() != 0)
			emp.setPhone(e.getPhone());
		
		entityManager.merge(emp);
		return true;
	}

	@Override
	public Project getProjectDetailsById(String id) {
		Employee emp = entityManager.find(Employee.class, id);
		Project tp = emp.getProject();
		Project p = null;
		if(tp != null)
		{
		Set<Employee> set = tp.getEmployees();
		Set<Employee> new_set = new HashSet<Employee>();
		for(Employee e : set) {
			Employee te = new Employee(e.getEmp_id(), e.getName(), null, null, 0, null, null);
			new_set.add(te);
		}
		Client c = tp.getClient();
		Client tc = null;
		if(c != null)
			tc = new Client(c.getClient_id(), c.getName(), c.getRelationship_date(), c.getEmail(), null, null, null);
			p = new Project(tp.getProject_id(), tp.getProject_name(), tp.getStart_date(), tp.getEnd_date(), tc, new_set);
		}
		return p;
	}

	@Override
	public boolean assignProjectToEmployee(String emp_id, String project_id) {
		Employee emp = entityManager.find(Employee.class, emp_id);
		if(emp.getProject() != null)
			return false;
		Project p = entityManager.find(Project.class, project_id);
		emp.setProject(p);
		return true;
	}

	@Override
	public boolean releaseFromProject(String emp_id) {
		Employee emp = entityManager.find(Employee.class, emp_id);
		if(emp.getProject() == null)
			return false;
		emp.setProject(null);
		return true;
	}

	@Override
	public List<Employee> getEmployeesOnBench() {
		List<Employee> list=entityManager.createQuery("from Employee emp where emp.project is null",Employee.class).getResultList();
		List<Employee> nlist = new ArrayList<Employee>();
		for(Employee e : list) {
			Project p = e.getProject();
			Project tp = null;
			if(p != null)
				tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date());
			Employee emp = new Employee(e.getEmp_id(), e.getName(), e.getDept(), e.getEmail(), e.getPhone(), e.getJoining_date(), tp, e.getPassword());
			nlist.add(emp);
		}
		return nlist;
	}
	
	public String getEmployeeId() {
		String id = null;
		String sql = "select max(emp_id) from employee";
		String tmp_id=(String)entityManager.createNativeQuery(sql).getSingleResult();

		if(tmp_id == null)
			id = "JTC-001";
		else
		{
			tmp_id = tmp_id.substring(4);
			int id_no = Integer.parseInt(tmp_id);
			if(id_no < 9)
				id = "JTC-00" + Integer.toString(id_no + 1);
			else if(id_no < 99)
				id = "JTC-0" + Integer.toString(id_no + 1);
			else
				id = "JTC-" + Integer.toString(id_no + 1);
		}

		return id;
	}
	

}
