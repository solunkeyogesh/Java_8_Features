package com.main.basic.oops.solid.srp.badpractise;

import java.util.List;

public class Invoice {

	private String customer;
	private List<Double> items;

	public Invoice(String customer, List<Double> items) {
		this.customer = customer;
		this.items = items;
	}

	public double calculateTotal() {
		return items.stream().mapToDouble(Double::doubleValue).sum();
	}

	public void printInvoice() {
		System.out.println("Customer: " + customer);
		items.forEach(i -> System.out.println("Item: $" + i));
		System.out.println("Total: $" + calculateTotal());
	}

	public void saveToDatabase() {
		System.out.println("Saving invoice for " + customer + " to database...");
	}

	public void sendEmail() {
		System.out.println("Sending email to " + customer + " with invoice details...");
	}
}
