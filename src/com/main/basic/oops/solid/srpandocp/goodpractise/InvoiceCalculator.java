package com.main.basic.oops.solid.srpandocp.goodpractise;

public class InvoiceCalculator {

	public double calculateTotal(Invoice invoice) {
		return invoice.getItems().stream().mapToDouble(Double::doubleValue).sum();
	}
}
