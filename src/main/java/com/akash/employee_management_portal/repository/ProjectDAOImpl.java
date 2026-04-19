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
import com.akash.employee_management_portal.model.ContactPerson;
import com.akash.employee_management_portal.model.Employee;
import com.akash.employee_management_portal.model.Project;

@Repository("pdao")
@Transactional
public class ProjectDAOImpl implements ProjectDAO {

	@PersistenceContext
	EntityManager entityManager;
	
	@Override
	public boolean createProject(Project p) {
		p.setProject_id(getProjectId());
		System.out.println(p);
		try {
		entityManager.persist(p);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateProject(Project p) {
		Project tp = entityManager.find(Project.class, p.getProject_id());
		if(tp == null)
			return false;
		if(p.getProject_name() != null)
			tp.setProject_name(p.getProject_name());
		
		if(p.getStart_date() != null)
			tp.setStart_date(p.getStart_date());
		
		if(p.getEnd_date() != null)
			tp.setEnd_date(p.getEnd_date());
		
		entityManager.merge(tp);
		return true;
	}

	@Override
	public boolean deleteProject(String Project_id) {
		Project p = entityManager.find(Project.class, Project_id);
		if(p != null)
		{
			entityManager.remove(p);
			return true;
		}
		return false;
	}

	@Override
	public Project getProjectDetailsById(String project_id) {
		Project tp = entityManager.find(Project.class, project_id);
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
	public List<Project> getAllProjects() {
		List<Project> list=entityManager.createQuery("from Project p",Project.class).getResultList();
		List<Project> nlist = new ArrayList<Project>();
		for(Project p : list) {
			Client c = p.getClient();
			Client tc = null;
			if(c != null)
				tc = new Client(c.getClient_id(), c.getName(), c.getRelationship_date(), c.getEmail(), null, null, null);
			Set<Employee> set = p.getEmployees();
			Set<Employee> new_set = new HashSet<Employee>();
			for(Employee e : set) {
				Employee te = new Employee(e.getEmp_id(), e.getName(), null, null, 0, null, null);
				new_set.add(te);
			}
			Project tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date(), tc, new_set);
			nlist.add(tp);
		}
		return nlist;
	}

	@Override
	public boolean assignProjectToClient(String project_id, String client_id) {
		Project p = entityManager.find(Project.class, project_id);
		Client c = entityManager.find(Client.class, client_id);
		if(p.getClient()!=null)
			return false;
		p.setClient(c);
		return true;
	}

	@Override
	public List<Project> getProjectDetailsByClientId(String client_id) {
		Client cl = entityManager.find(Client.class, client_id);
		List<Project> nlist = new ArrayList<Project>();
		if(cl != null)
		{
		Set<Project> set = cl.getProjects();
		
		for(Project p : set) {
			Client c = p.getClient();
			Client tc = null;
			if(c != null)
				tc = new Client(c.getClient_id(), c.getName(), c.getRelationship_date(), c.getEmail(), null, null, null);
			Set<Employee> set1 = p.getEmployees();
			Set<Employee> new_set1 = new HashSet<Employee>();
			for(Employee e : set1) {
				Employee te = new Employee(e.getEmp_id(), e.getName(), null, null, 0, null, null);
				new_set1.add(te);
			}
			Project tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date(), tc, new_set1);
			nlist.add(tp);
		}
		}
		return nlist;
	}
	
	public String getProjectId() {
	String id = null;
	String sql = "select max(project_id) from project";
	String tmp_id=(String)entityManager.createNativeQuery(sql).getSingleResult();

	if(tmp_id == null)
		id = "Project-001";
	else
	{
		tmp_id = tmp_id.substring(8);
		int id_no = Integer.parseInt(tmp_id);
		if(id_no < 9)
			id = "Project-00" + Integer.toString(id_no + 1);
		else if(id_no < 99)
			id = "Project-0" + Integer.toString(id_no + 1);
		else
			id = "Project-" + Integer.toString(id_no + 1);
	}

	return id;
}

}
