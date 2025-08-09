package com.main.java.optional;
public record Author(String name, String nationality) {

	@Override
	public String toString() {
		return "Author [name=" + name + ", nationality=" + nationality + "]";
	}
   
}