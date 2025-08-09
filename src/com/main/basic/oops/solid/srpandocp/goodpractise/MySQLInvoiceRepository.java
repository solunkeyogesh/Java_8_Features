package com.main.basic.oops.solid.srpandocp.goodpractise;

public class MySQLInvoiceRepository implements InvoiceRepository {
	public void save(Invoice invoice) {
		System.out.println("Saving to MySQL for customer: " + invoice.getCustomer());
		// JDBC logic for MySQL (mocked)
	}
}
