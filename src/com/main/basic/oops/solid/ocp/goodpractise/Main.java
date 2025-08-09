package com.main.basic.oops.solid.ocp.goodpractise;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		Invoice invoice = new Invoice("Yogesh", Arrays.asList(100.0, 250.0, 150.0));

		// Choose the desired DB at runtime:
		InvoiceRepository mysqlRepo = new MySQLInvoiceRepository();
		InvoiceRepository postgresRepo = new PostgreSQLInvoiceRepository();
		InvoiceRepository mongoRepo = new MongoDBInvoiceRepository();

		// Inject the selected repo into service
		InvoiceService service1 = new InvoiceService(mysqlRepo);
		InvoiceService service2 = new InvoiceService(postgresRepo);
		InvoiceService service3 = new InvoiceService(mongoRepo);

		service1.processInvoice(invoice);
		service2.processInvoice(invoice);
		service3.processInvoice(invoice);
	}
}
