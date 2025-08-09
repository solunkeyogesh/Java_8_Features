package com.main.basic.oops.solid.srpandocp.goodpractise;

import java.util.List;

public class Invoice {
	private String customer;
	private List<Double> items;

	public Invoice(String customer, List<Double> items) {
		this.customer = customer;
		this.items = items;
	}

	public String getCustomer() {
		return customer;
	}

	public List<Double> getItems() {
		return items;
	}
}
