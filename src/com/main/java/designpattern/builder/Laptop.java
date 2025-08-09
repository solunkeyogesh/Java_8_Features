package com.main.java.designpattern.builder;

public class Laptop {

	private String brand;
	private int ram;
	private int storage;

	public static class Builder {

		private String brand;
		private int ram;
		private int storage;

		public Builder brand(String brand) {
			this.brand = brand;
			return this;
		}

		public Builder ram(int ram) {
			this.ram = ram;
			return this;
		}

		public Builder storage(int storage) {
			this.storage = storage;
			return this;
		}

		public Laptop build() {
			Laptop laptop = new Laptop();

			laptop.brand = brand;
			laptop.ram = ram;
			laptop.storage = storage;

			return laptop;
		}

	}

	@Override
	public String toString() {
		return "Laptop [brand=" + brand + ", ram=" + ram + ", storage=" + storage + "]";
	}

	public static void main(String[] args) {
		// Laptop lap = new Laptop.Builder().brand("HP").ram(8).storage(100).Build();
		Laptop.Builder builder = new Laptop.Builder();
		builder.brand("Lenovo");
		builder.ram(8);
		builder.storage(256);
		Laptop laptop4 = builder.build();
		System.out.println(laptop4);

	}
}
