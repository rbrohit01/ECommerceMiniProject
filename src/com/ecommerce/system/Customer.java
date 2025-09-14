package com.ecommerce.system;

public class Customer {
	private int id;
	private String name;
	private String emailId;

	public Customer(int id, String name, String email) {
		this.id = id;
		this.name = name;
		this.emailId = email;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmailId() {
		return emailId;
	}

	public void displayCustomer() {
		System.out.println(name + "(" + emailId + ")");
	}

}
