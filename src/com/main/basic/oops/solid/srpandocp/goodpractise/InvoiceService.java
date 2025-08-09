package com.main.basic.oops.solid.srpandocp.goodpractise;

public class InvoiceService {
	private InvoiceRepository repository;

	public InvoiceService(InvoiceRepository repository) {
		this.repository = repository;
	}

	public void processInvoice(Invoice invoice) {
		repository.save(invoice);
	}
}
