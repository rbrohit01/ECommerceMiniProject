package com.ecommerce.system;

import java.util.*;

public class Cart {
	private List<Product> products = new ArrayList<>();

	public void addProduct(Product product) {
		products.add(product);
		System.out.println(product.getName() + "Product added to cart.");
	}

	public void removeProduct(int productId) {
		products.removeIf(p -> p.getId() == productId);
		System.out.println("Product remove from cart");
	}

	public void viewCart() {
		System.out.println("Cart Items");
		for (Product p : products) {
			p.displayProduct();
		}
	}

	public double calculateTotal() {
		double total = 0;
		for (Product p : products) {
			total += p.getPrice();
		}
		return total;
	}

	public List<Product> getProducts() {
		return products;
	}

}
