package com.main.basic.oops.solid.isp.goodpractise;

public class TestingISP {

	public static void main(String[] args) {
		Workable work = new HumanWorker();

		Workable robot_working = new RobotWorker();

		robot_working.work();
		work.work();
	}

}
