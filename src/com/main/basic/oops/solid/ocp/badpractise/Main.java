package com.main.basic.oops.solid.ocp.badpractise;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		Invoice invoice = new Invoice("Yogesh", Arrays.asList(100.0, 200.0, 300.0));

		InvoiceRepository repo = new InvoiceRepository();

		repo.save(invoice, "mysql");
		repo.save(invoice, "postgres");
		repo.save(invoice, "mongodb");
	}
}
