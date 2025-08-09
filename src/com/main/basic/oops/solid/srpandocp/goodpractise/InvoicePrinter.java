package com.main.basic.oops.solid.srpandocp.goodpractise;

public class InvoicePrinter {

	public void print(Invoice invoice, double total) {
		System.out.println("Customer: " + invoice.getCustomer());
		invoice.getItems().forEach(i -> System.out.println("Item: $" + i));
		System.out.println("Total: $" + total);
	}
}
