package com.main.basic.oops.solid.isp.badpractise;

public class RobotWorker implements Worker {
	public void work() {
		System.out.println("Working...");
	}

	public void eat() {
		throw new UnsupportedOperationException("Robot doesn't eat");
	}

	public void sleep() {
		throw new UnsupportedOperationException("Robot doesn't sleep");
	}
}
