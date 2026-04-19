package com.akash.employee_management_portal.controller;



import com.akash.employee_management_portal.model.Admin;
import com.akash.employee_management_portal.model.Client;
import com.akash.employee_management_portal.model.ContactPerson;
import com.akash.employee_management_portal.model.Employee;
import com.akash.employee_management_portal.model.Project;
import com.akash.employee_management_portal.model.User;
import com.akash.employee_management_portal.model.User1;
import com.akash.employee_management_portal.model.User2;
import com.akash.employee_management_portal.repository.ClientDAO;
import com.akash.employee_management_portal.repository.EmployeeDAO;
import com.akash.employee_management_portal.repository.ProjectDAO;
import com.akash.employee_management_portal.service.JWTService;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class MainController {

	@Autowired
	EmployeeDAO edao;
	
	@Autowired
	ProjectDAO pdao;
	
	@Autowired
	ClientDAO cdao;
	
	@Autowired
	AuthenticationManager am;
	
	@Autowired
	JWTService jwtService;
	
	@PostMapping("/adminLogin")
	public String adminLogin(@RequestBody Admin admin) {
		System.out.println(admin);
		Authentication auth = am.authenticate(new UsernamePasswordAuthenticationToken(admin.getUsername(), admin.getPassword()));
		System.out.println(auth.getAuthorities().toArray()[0].toString());
		if(auth.isAuthenticated() && auth.getAuthorities().toArray()[0].toString().equals("ADMIN"))
		{
			
			return jwtService.generateToken(admin.getUsername());
		}
		return "Error"; 
	}
	
	@PostMapping("/employeeLogin")
	public String employeeLogin(@RequestBody Employee emp) {
		System.out.println(emp);
		Authentication auth = am.authenticate(new UsernamePasswordAuthenticationToken(emp.getEmp_id(), emp.getPassword()));
		System.out.println(auth.getAuthorities().toArray()[0].toString());
		if(auth.isAuthenticated() && auth.getAuthorities().toArray()[0].toString().equals("EMPLOYEE"))
		{
			
			return jwtService.generateToken(emp.getEmp_id());
		}
		return "Error"; 
	}
	
	@PostMapping("/clientLogin")
	public String clientLogin(@RequestBody Client cl) {
		System.out.println(cl);
		Authentication auth = am.authenticate(new UsernamePasswordAuthenticationToken(cl.getClient_id(), cl.getPassword()));
		System.out.println(auth.getAuthorities().toArray()[0].toString());
		if(auth.isAuthenticated() && auth.getAuthorities().toArray()[0].toString().equals("CLIENT"))
		{
			
			return jwtService.generateToken(cl.getClient_id());
		}
		return "Error"; 
	}
	
	//Employee Resource
	
	@PostMapping("/admin/addEmployee")
	public String addEmployee(@RequestBody Employee e) {
		System.out.println(e);
		return edao.addEmployee(e) == true ? "Data Inserted" : "Some Error Occrued";
	}
	
	@GetMapping("/getEmployeeById")
	public Object getEmployeeById(@RequestParam String id) {
		Employee e = edao.getEmployeeById(id);
		return e==null ? "No Employee exists : "+id : e;
	}
	
	@GetMapping("admin/getAllEmployees")
	public Object getAllEmployees() {
		List<Employee> list = edao.getAllEmployees();
		return list.size() == 0 ? "No Employee exists" : list;
	}
	
	@GetMapping("admin/getEmployeeByEmail")
	public Object getEmployeeByEmail(@RequestParam String email) {
		Employee e =edao.getEmployeeByEmail(email);
		return e==null ? "No Employee exists : "+email : e;
	}
	
	@GetMapping("admin/getEmployeesByJoiningDateRange")
	public Object getEmployeesByJoiningDateRange(@RequestParam String start_date, @RequestParam String end_date) {
		List<Employee> list=edao.getEmployeesByJoiningDateRange(start_date, end_date);
		return  list.size() == 0 ? "No Employee exists" : list;
	}
	
	@PostMapping("/admin/deleteEmployee")
	public String deleteEmployee(@RequestBody Employee emp) {
		
		return edao.deleteEmployee(emp.getEmp_id()) == true ? "Data Deleted" : "Some Error Occrued : Employee does not exists";
	}
	
	@PostMapping("/admin/updateEmployee")
	public String updateEmployee(@RequestBody Employee emp) {
		
		return edao.updateEmployee(emp) == true ? "Data Updated" : "Some Error Occrued : Employee does not exists";
	}
	
	@GetMapping("admin/getProjectDetailsById")
	public Object getProjectDetailsById(@RequestParam String id) {
		Employee emp = edao.getEmployeeById(id);
		if(emp == null)
			return "No Employee Exists";
		Project p = edao.getProjectDetailsById(id);
		return p == null ? "No project assigned to Employee : " + id : p;		
	}
	
	@PostMapping("/admin/assignProjectToEmployee")
	public String assignProjectToEmployee(@RequestBody User user) {
		
		Employee emp = edao.getEmployeeById(user.getEmp_id());
		if(emp == null)
			return "No Employee exists : "+user.getEmp_id();
		Project pr = pdao.getProjectDetailsById(user.getProject_id());
		if(pr == null)
			return "No Project exists : "+user.getProject_id();
		
		return edao.assignProjectToEmployee(user.getEmp_id(), user.getProject_id()) == true ? "Project assigned to Employee " : "One Project is already assigned to employee, Please remove this first!!";
	}
	
	@PostMapping("/admin/releaseFromProject")
	public String releaseFromProject(@RequestBody Employee e) {
		String id = e.getEmp_id();
		Employee emp = edao.getEmployeeById(id);
		if(emp == null)
			return "No Employee exists : "+id;
		
		return edao.releaseFromProject(id) == true ? "Project removed from Employee " +id: "No Project is assigned to Employee : "+id;
	}
	
	@GetMapping("admin/getEmployeesOnBench")
	public Object getEmployeesOnBench() {
		List<Employee> list=edao.getEmployeesOnBench();
		return  list.size() == 0 ? "No Employees on Bench" : list;
	}
	
	//Project Resource
	
	@PostMapping("/admin/createProject")
	public String createProject(@RequestBody Project p) {
		System.out.println(p);
		return pdao.createProject(p) == true ? "Data Inserted" : "Some Error Occrued";
	}
	
	@PostMapping("/admin/updateProject")
	public String updateProject(@RequestBody Project p) {
		
		return pdao.updateProject(p) == true ? "Data Updated" : "Some Error Occrued : Project does not exists";
	}
	
	@PostMapping("/admin/deleteProject")
	public String deleteProject(@RequestBody Project p) {
		
		return pdao.deleteProject(p.getProject_id()) == true ? "Data Deleted" : "Some Error Occrued : Project does not exists";
	}
	
	@GetMapping("/admin/getProjectDetailsByPid")
	public Object getProjectDetailsByPid(@RequestParam String id) {
		Project p = pdao.getProjectDetailsById(id);
		return p==null ? "No Project exists : "+id : p;
	}
	
	@PostMapping("/admin/assignProjectToClient")
	public String assignProjectToClient(@RequestBody User1 user) {
		
		Client c = cdao.getClientDetailsById(user.getClient_id());
		if(c == null)
			return "No Client exists : "+user.getClient_id();
		Project pr = pdao.getProjectDetailsById(user.getProject_id());
		if(pr == null)
			return "No Project exists : "+user.getProject_id(); 
		
		return pdao.assignProjectToClient(user.getProject_id(), user.getClient_id()) == true ? "Project assigned to Client " : "Some Error : Project is already assigned to a Client";
	}
	
	@GetMapping("admin/getProjectDetailsByClientId")
	public Object getProjectDetailsByClientId(@RequestParam String id) {
		if(cdao.getClientDetailsById(id) == null)
			return "Client does not exists";
		List<Project> list = pdao.getProjectDetailsByClientId(id);
		return  list.size() == 0 ? "Client has no project" : list;
	}
	
	
	
	//client resources
	
	@PostMapping("/admin/createClient")
	public String createClient(@RequestBody Client c) {
		System.out.println(c);
		return cdao.createClient(c) == true ? "Data Inserted" : "Some Error Occrued";
	}
	
	@GetMapping("getClientById")
	public Object getClientById(@RequestParam String id) {
		Client c = cdao.getClientDetailsById(id);
		return c==null ? "No Client exists : "+id : c;
	}
	
	
	@PostMapping("/admin/removeClient")
	public String removeClient(@RequestBody Client c) {
		return cdao.removeClinet(c.getClient_id()) == true ? "Data Deleted" : "Some Error Occrued : Client does not exists";
	}
	
	@PostMapping("/admin/updateClient")
	public String updateClient(@RequestBody Client c) {
		
		return cdao.updateClient(c) == true ? "Data Updated" : "Some Error Occrued : Client does not exists";
	}
	
	@GetMapping("admin/getClientDetailsByEmail")
	public Object getClientDetailsByEmail(@RequestParam String email) {
		Client c= cdao.getClientDetailsByEmail(email);
		return c==null ? "No Client exists : "+email : c;
	}
	
	@PostMapping("/admin/createContactPerson")
	public String createContactPerson(@RequestBody ContactPerson cp) {
		System.out.println(cp);
		return cdao.createContactPerson(cp) == true ? "Data Inserted" : "Some Error Occrued";
	}
	
	@PostMapping("/admin/assignContactPersonToClient")
	public String assignContactPersonToClient(@RequestBody User2 user) {
		
		Client c = cdao.getClientDetailsById(user.getClient_id());
		if(c == null)
			return "No Client exists : "+user.getClient_id();
		ContactPerson cp = cdao.getContactDetailsById(user.getContact_id());
		if(cp == null)
			return "No Contact Person exists : "+user.getContact_id(); 
		
		return cdao.assignContactPersonToClient(user.getContact_id(), user.getClient_id()) == true ? "Contact assigned to Client " : "Some Error : Contact is already assigned to a Client";
	}
	
	@PostMapping("/admin/removeContactPerson")
	public String removeContactPerson(@RequestBody ContactPerson cp) {
		return cdao.removeContactPerson(cp.getContact_id()) == true ? "Data Deleted" : "Some Error Occrued : contact person does not exist";
	}
	
	@GetMapping("/admin/getContactDetailsById")
	public Object getContactDetailsById(@RequestParam String id) {
		ContactPerson cp = cdao.getContactDetailsById(id);
		return cp==null ? "No Contact Person exists : "+id : cp;
	}
	
	
	
	
}
