package com.akash.employee_management_portal.model;

public class User2 {

	private String contact_id;
	private String client_id;
	
	public User2(String contact_id, String client_id) {
		super();
		this.contact_id = contact_id;
		this.client_id = client_id;
	}

	public String getContact_id() {
		return contact_id;
	}

	public void setContact_id(String contact_id) {
		this.contact_id = contact_id;
	}

	public String getClient_id() {
		return client_id;
	}

	public void setClient_id(String client_id) {
		this.client_id = client_id;
	}

	@Override
	public String toString() {
		return "User2 [contact_id=" + contact_id + ", client_id=" + client_id + "]";
	}
	
	
	
	
}
