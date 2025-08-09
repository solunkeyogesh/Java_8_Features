package com.main.basic.oops.solid.isp.badpractise;

public class HumanWorker implements Worker {
	public void work() {
		System.out.println("Working...");
	}

	public void eat() {
		System.out.println("Eating...");
	}

	public void sleep() {
		System.out.println("Sleeping...");
	}
}
