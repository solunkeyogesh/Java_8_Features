package com.main.basic.oops.solid.lsp.badpractise;

public class BirdTest {
	public static void makeBirdFly(Bird bird) {
		bird.fly(); // Might crash!
	}

	public static void main(String[] args) {
		Bird sparrow = new Sparrow();
		Bird ostrich = new Ostrich();

		makeBirdFly(sparrow); // OK
		makeBirdFly(ostrich); // ❌ Crashes at runtime!
	}
}
