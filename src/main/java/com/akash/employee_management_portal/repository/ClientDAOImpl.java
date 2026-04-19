package com.akash.employee_management_portal.repository;

import java.util.HashSet;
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

@Repository("cdao")
@Transactional
public class ClientDAOImpl implements ClientDAO{

	@PersistenceContext
	EntityManager entityManager;
	


	@Override
	public boolean createClient(Client c) {
		c.setClient_id(getClientId());
		c.setPassword(new BCryptPasswordEncoder(12).encode(c.getPassword()));
		System.out.println(c);
		try {
		entityManager.persist(c);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean removeClinet(String client_id) {
		
		Client c = entityManager.find(Client.class, client_id);
		if(c != null)
		{
			entityManager.remove(c);
			return true;
		}
		return false;
	}

	@Override
	public boolean updateClient(Client c) {
		Client cp  = entityManager.find(Client.class, c.getClient_id());
		if(cp== null)
			return false;
		if(c.getName() != null)
			cp.setName(c.getName());
		
		if(c.getEmail() != null)
			cp.setEmail(c.getEmail());
		
		if(c.getPassword() != null)
			cp.setPassword(c.getPassword());
		
		entityManager.merge(cp);
		return true;
	}

	@Override
	public Client getClientDetailsById(String client_id) {
		Client c = entityManager.find(Client.class, client_id);
		Client tc = null;
		if(c != null)
		{
		Set<Project> set = c.getProjects();
		Set<Project> new_set = new HashSet<Project>();
		for(Project p : set) {
			Project tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date(), null, null);
			new_set.add(tp);
		}
		
		Set<ContactPerson> set1 = c.getContacts();
		Set<ContactPerson> new_set1 = new HashSet<ContactPerson>();
		for(ContactPerson cp : set1) {
			ContactPerson tcp = new ContactPerson(cp.getContact_id(), cp.getName(), cp.getEmail(), cp.getPhone(),cp.getDesignation(), null);
			new_set1.add(tcp);
		}
		tc = new Client(c.getClient_id(), c.getName(), c.getRelationship_date(), c.getEmail(), c.getPassword(), new_set, new_set1);
		
		}
		return tc;
	}

	@Override
	public Client getClientDetailsByEmail(String email) {
		Client c = entityManager.createQuery("from Client c where c.email = '"+email+"'", Client.class).getSingleResult();
		Client tc = null;
		if(c != null)
		{
		Set<Project> set = c.getProjects();
		Set<Project> new_set = new HashSet<Project>();
		for(Project p : set) {
			Project tp = new Project(p.getProject_id(), p.getProject_name(), p.getStart_date(), p.getEnd_date(), null, null);
			new_set.add(tp);
		}
		
		Set<ContactPerson> set1 = c.getContacts();
		Set<ContactPerson> new_set1 = new HashSet<ContactPerson>();
		for(ContactPerson cp : set1) {
			ContactPerson tcp = new ContactPerson(cp.getContact_id(), cp.getName(), cp.getEmail(), cp.getPhone(),cp.getDesignation(), null);
			new_set1.add(tcp);
		}
		tc = new Client(c.getClient_id(), c.getName(), c.getRelationship_date(), c.getEmail(), c.getPassword(), new_set, new_set1);
		
		}
		return tc;
	}

	@Override
	public boolean createContactPerson(ContactPerson cp) {
		cp.setContact_id(getContactId());
		System.out.println(cp);
		try {
		entityManager.persist(cp);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}
	
	@Override
	public boolean assignContactPersonToClient(String contact_id, String client_id) {
		ContactPerson cp = entityManager.find(ContactPerson.class, contact_id);
		Client c = entityManager.find(Client.class, client_id);
		if(cp.getClient()!=null)
			return false;
		cp.setClient(c);
		return true;
	}

	@Override
	public boolean removeContactPerson(String contact_id) {
		ContactPerson cp = entityManager.find(ContactPerson.class, contact_id);
		if(cp != null)
		{
			entityManager.remove(cp);
			return true;
		}
		return false;
	}

	@Override
	public ContactPerson getContactDetailsById(String contact_id) {
		ContactPerson cp = entityManager.find(ContactPerson.class, contact_id);
		ContactPerson tcp = null;
		if(cp != null)
		{
		 Client c = cp.getClient();
		 Client tc = null;
		 if(c!=null) {
			 tc = new Client(c.getClient_id(), c.getName(), c.getRelationship_date(), c.getEmail(), c.getPassword(), null, null);
		 }
		  
		tcp = new ContactPerson(cp.getContact_id(), cp.getName(), cp.getEmail(), cp.getPhone(), cp.getDesignation(), tc);
		
		}
		return tcp;
	}
	
	public String getClientId() {
	String id = null;
	String sql = "select max(client_id) from client";
	String tmp_id=(String)entityManager.createNativeQuery(sql).getSingleResult();

	if(tmp_id == null)
		id = "Client-001";
	else
	{
		tmp_id = tmp_id.substring(7);
		int id_no = Integer.parseInt(tmp_id);
		if(id_no < 9)
			id = "Client-00" + Integer.toString(id_no + 1);
		else if(id_no < 99)
			id = "Client-0" + Integer.toString(id_no + 1);
		else
			id = "Client-" + Integer.toString(id_no + 1);
	}

	return id;
}
	
	public String getContactId() {
	String id = null;
	String sql = "select max(contact_id) from contactperson";
	String tmp_id=(String)entityManager.createNativeQuery(sql).getSingleResult();

	if(tmp_id == null)
		id = "Contact-001";
	else
	{
		tmp_id = tmp_id.substring(8);
		int id_no = Integer.parseInt(tmp_id);
		if(id_no < 9)
			id = "Contact-00" + Integer.toString(id_no + 1);
		else if(id_no < 99)
			id = "Contact-0" + Integer.toString(id_no + 1);
		else
			id = "Contact-" + Integer.toString(id_no + 1);
	}

	return id;
}

}
