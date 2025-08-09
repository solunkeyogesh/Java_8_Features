package com.main.basic.oops.solid.ocp.goodpractise;

public class PostgreSQLInvoiceRepository implements InvoiceRepository {
	public void save(Invoice invoice) {
		System.out.println("Saving to PostgreSQL for customer: " + invoice.getCustomer());
		// JDBC logic for PostgreSQL (mocked)
	}
}
