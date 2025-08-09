package com.main.java.designpattern.builder;

public class Main {
	public static void main(String[] args) {
		// Module 1
		AppLogger.INSTANCE.log("User login successful");

		// Module 2
		AppLogger.INSTANCE.log("Data processed for order #1234");

		// Module 3
		AppLogger.INSTANCE.log("Error: Payment gateway timeout");
	}
}