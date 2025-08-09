package com.main.java.string;

public class HeapStringConstantPool {
	public static void main(String[] args) {

		String s1 = new String("You cannot change Me");
		String s2 = new String("You cannot change Me");
		System.out.println(s1 == s2); // false - different objects in heap

		String s3 = "You cannot change Me";
		System.out.println(s1 == s3); // false - heap vs string pool

		String s4 = "You cannot change Me";
		System.out.println(s3 == s4); // true - both in string pool

		String s5 = "You cannot " + "change Me";
		System.out.println(s4 == s5); // true - compile-time concatenation (string pool)

		String s6 = "You cannot ";
		String s7 = s6 + "change Me";
		System.out.println(s4 == s7); // false - runtime concatenation creates new object in heap

		final String s8 = "You cannot ";
		String s9 = s8 + "change Me";
		System.out.println(s4 == s9); // true - final constant -> compile-time concatenation (string pool)
	}
}
