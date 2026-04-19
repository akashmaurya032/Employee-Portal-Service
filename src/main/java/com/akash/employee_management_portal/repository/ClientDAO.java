package com.akash.employee_management_portal.repository;

import com.akash.employee_management_portal.model.Client;
import com.akash.employee_management_portal.model.ContactPerson;

public interface ClientDAO {


	boolean createClient(Client c);

	boolean removeClinet(String client_id);

	boolean updateClient(Client c);

	Client getClientDetailsById(String client_id);

	Client getClientDetailsByEmail(String email);

	boolean createContactPerson(ContactPerson cp);

	boolean removeContactPerson(String contact_id);

	ContactPerson getContactDetailsById(String contact_id);
	
	public boolean assignContactPersonToClient(String contact_id, String client_id);
}
