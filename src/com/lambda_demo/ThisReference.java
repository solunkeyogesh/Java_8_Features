package com.lambda_demo;

public class ThisReference {
	public void show() {
		Runnable lambda = () -> {
			System.out.println(this); // Refers to ThisReference class
		};
		lambda.run();
	}

	public String toString() {
		return "ThisReference Instance";
	}

	public static void main(String[] args) {
		new ThisReference().show();
	}
}
