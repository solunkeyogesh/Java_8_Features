package com.main.basic.oops.solid.lsp.goodpractise;

interface Bird {
	void eat();
}

interface Flyable {
	void fly();
}

class Sparrow implements Bird, Flyable {
	public void eat() {
		System.out.println("Sparrow eats seeds");
	}

	public void fly() {
		System.out.println("Sparrow flies high");
	}
}

class Ostrich implements Bird {
	public void eat() {
		System.out.println("Ostrich eats fruits");
	}
}
