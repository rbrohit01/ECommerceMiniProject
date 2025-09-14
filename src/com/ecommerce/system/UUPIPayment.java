package com.ecommerce.system;

public class UUPIPayment extends Payment {
	private String upiId;

	public UUPIPayment(double amount, String upiId) {
		super(amount);
		this.upiId = upiId;
	}

	@Override
	public void pay() {
		System.out.println("Paid " + amount + " using UPI ID: " + upiId);
	}

}
