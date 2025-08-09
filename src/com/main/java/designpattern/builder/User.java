package com.main.java.designpattern.builder;

public class User {

	String name;
	int id;
	String address;

	public static class Builder {
		String name;
		int id;
		String address;

		public Builder name(String n) {
			this.name = n;
			return this;
		}

		public Builder id(int id) {
			this.id = id;
			return this;
		}

		public Builder address(String address) {
			this.address = address;
			return this;
		}

		public User Build() {

			User user = new User();

			user.address = address;
			user.id = id;
			user.name = name;

			return user;

		}

	}

}
