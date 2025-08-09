package com.main.basic.oops.solid.lsp.goodpractise;

public class BirdTest {
	public static void makeItFly(Flyable bird) {
		bird.fly();
	}

	public static void main(String[] args) {
		Flyable sparrow = new Sparrow();
		// Ostrich doesn't implement Flyable, so can't pass here
		makeItFly(sparrow); // ✅ OK
	}
}
