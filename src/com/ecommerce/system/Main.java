package com.ecommerce.system;

public class Main {

	public static void main(String[] args) {
		Product p1 = new Product(1, "Mobile", 5000);
		Product p2 = new Product(2, "TV", 1500);
		Product p3 = new Product(3, "Laptop", 10000);

		Customer c1 = new Customer(101, "Rohit", "rbrohit99@gmail.com");

		Cart cart = new Cart();
		cart.addProduct(p1);
		cart.addProduct(p2);
		cart.addProduct(p3);

		DiscountStrategy discount = new PercentageDiscount(10);

		Order order = new Order(001, c1, cart, discount);

		Payment payment = new UUPIPayment(cart.calculateTotal(), "rdb@uip.com");
		order.placeOrder(payment);

	}

}
