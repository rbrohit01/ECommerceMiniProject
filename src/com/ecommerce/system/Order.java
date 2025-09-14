package com.ecommerce.system;

public class Order {
	private int orderId;
	private Customer customer;
	private Cart cart;
	private double totalAmount;

	public Order(int orderId,Customer customer, Cart cart, DiscountStrategy discount ) {
		this.orderId=orderId;
		this.customer=customer;
		this.cart=cart;
		this.totalAmount=discount.applyDiscount(cart.calculateTotal());;
	}
	public void placeOrder(Payment payment) {
        System.out.println("\nPlacing Order " + orderId);
        customer.displayCustomer();
        cart.viewCart();
        System.out.println("Final Amount: " + totalAmount);
        payment.pay();
        System.out.println("Order placed successfully!\n");
    }
	
}
