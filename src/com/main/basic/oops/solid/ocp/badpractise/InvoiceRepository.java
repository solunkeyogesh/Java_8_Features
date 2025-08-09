package com.main.basic.oops.solid.ocp.badpractise;

public class InvoiceRepository {

	public void save(Invoice invoice, String dbType) {
		if (dbType.equalsIgnoreCase("mysql")) {
			System.out.println("Saving to MySQL for customer: " + invoice.getCustomer());
			// JDBC code to save to MySQL
		} else if (dbType.equalsIgnoreCase("postgres")) {
			System.out.println("Saving to PostgreSQL for customer: " + invoice.getCustomer());
			// JDBC code to save to PostgreSQL
		} else if (dbType.equalsIgnoreCase("mongodb")) {
			System.out.println("Saving to MongoDB for customer: " + invoice.getCustomer());
			// MongoDB logic
		} else {
			System.out.println("Unsupported DB type: " + dbType);
		}
	}
}
