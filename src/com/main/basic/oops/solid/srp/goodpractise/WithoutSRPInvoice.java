package com.main.basic.oops.solid.srp.goodpractise;

import java.util.Arrays;
import java.util.List;

public class WithoutSRPInvoice {

	private String customer;
	private List<Double> items;

	public WithoutSRPInvoice(String customer, List<Double> items) {
		this.customer = customer;
		this.items = items;
	}

	public double calculateTotal() {
		return items.stream().mapToDouble(Double::doubleValue).sum();
	}

	public void printWithoutSRPInvoice() {
		System.out.println("Customer: " + customer);
		items.forEach(i -> System.out.println("Item: $" + i));
		System.out.println("Total: $" + calculateTotal());
	}

	public void saveToDatabase() {
		System.out.println("Saving WithoutSRPInvoice for " + customer + " to database...");
	}

	public void sendEmail() {
		System.out.println("Sending email to " + customer + " with WithoutSRPInvoice details...");
	}

	public static void main(String[] args) {
		WithoutSRPInvoice invoice = new WithoutSRPInvoice("Yogesh", Arrays.asList(100.0, 250.0, 150.0));
		invoice.calculateTotal();
		invoice.printWithoutSRPInvoice();
		invoice.saveToDatabase();
	}
}
