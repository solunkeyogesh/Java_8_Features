package com.main.basic.oops.solid.srp.goodpractise;

public class InvoiceRepository {

	public void save(Invoice invoice) {
		System.out.println("Saving invoice for " + invoice.getCustomer() + " to database...");
		// Simulate DB save
	}
}
