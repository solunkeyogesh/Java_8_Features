package com.lambda_demo;

public class InstanceScope {
	int instanceVar = 42;
	static String staticVar = "Java";

	public void printValues() {
		Runnable r = () -> {
			System.out.println("Instance: " + instanceVar);
			System.out.println("Static: " + staticVar);
		};
		r.run();
	}

	public static void main(String[] args) {
		new InstanceScope().printValues();
	}
}
