package com.lambda_demo;

public class ClosureDemo {
	public static void main(String[] args) {
		String message = "Hello";

		Runnable r = () -> {

			System.out.println(message); // Captures variable from outer scope
		};

		r.run(); // Prints: Hello
	}
}
