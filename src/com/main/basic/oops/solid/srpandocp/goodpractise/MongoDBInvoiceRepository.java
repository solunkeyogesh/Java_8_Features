package com.main.basic.oops.solid.srpandocp.goodpractise;

public class MongoDBInvoiceRepository implements InvoiceRepository {
	public void save(Invoice invoice) {
		System.out.println("Saving to MongoDB for customer: " + invoice.getCustomer());
		// MongoDB logic (mocked)
	}
}
