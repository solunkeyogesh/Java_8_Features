package com.main.basic.oops.solid.isp.goodpractise;

public class HumanWorker implements Workable, Eatable, Sleepable {
	public void work() {
		System.out.println("Human is Working...");
	}

	public void eat() {
		System.out.println("Eating...");
	}

	public void sleep() {
		System.out.println("Sleeping...");
	}

}
