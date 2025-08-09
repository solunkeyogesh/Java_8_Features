package com.lambda_demo;

@FunctionalInterface
public interface MyFunction<T> {

	void sayHello(T t);

	default void show() {
		System.out.println("Default method");
	}

	static void log() {
		System.out.println("Static method");
	}
}
