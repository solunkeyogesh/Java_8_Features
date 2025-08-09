package com.main.basic.oops.solid.srpandocp.goodpractise;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {

		Invoice invoice = new Invoice("Yogesh", Arrays.asList(100.0, 250.0, 150.0));

		InvoiceCalculator calculator = new InvoiceCalculator();
		InvoicePrinter printer = new InvoicePrinter();
		InvoiceRepository repository = new PostgreSQLInvoiceRepository();
		EmailService emailService = new EmailService();

		double total = calculator.calculateTotal(invoice);

		printer.print(invoice, total);

		InvoiceService invoiceService = new InvoiceService(repository);
		invoiceService.processInvoice(invoice);

		emailService.sendEmail(invoice);
	}
}
