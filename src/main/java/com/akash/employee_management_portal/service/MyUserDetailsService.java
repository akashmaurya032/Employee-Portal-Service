package com.akash.employee_management_portal.service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.akash.employee_management_portal.model.Admin;
import com.akash.employee_management_portal.model.Client;
import com.akash.employee_management_portal.model.Employee;
import com.akash.employee_management_portal.model.UserPrincipalAdmin;
import com.akash.employee_management_portal.model.UserPrincipalClient;
import com.akash.employee_management_portal.model.UserPrincipalEmployee;

@Service
public class MyUserDetailsService implements UserDetailsService{

	@PersistenceContext
	EntityManager em;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Admin ad = em.find(Admin.class, username);
		System.out.println(ad);
		if(ad != null)
			return new UserPrincipalAdmin(ad);
		
		Employee emp = em.find(Employee.class, username);
		System.out.println(emp);
		if(emp != null)
			return new UserPrincipalEmployee(emp);
		
		Client cl = em.find(Client.class, username);
		System.out.println(cl);
		if(cl != null)
			return new UserPrincipalClient(cl);
		
		
		throw new UsernameNotFoundException(username+" : User not found");
	}

}
