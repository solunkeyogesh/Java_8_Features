package com.main.java.string;

public class Test {

	static void stringStudy() {
		String s = new String("Yogesh Solunke").concat("Solunke"); // if we break chain then output is different
		s.concat(" Yogi");
		System.out.println(s);

	}

	static void stringBufferStudy() {
		StringBuffer sb = new StringBuffer("Yogesh").append(" Rajendra ");
		sb.append("Solunke");
		System.out.println(sb);

	}

	static void stringStudy1() {
		String s1 = new String("Yogesh");
		String s2 = new String("Yogesh");
		System.out.println(s1 == s2); // ref are diff so false
		System.out.println(s1.equals(s2)); // Using String class equals so its content comparing so true

	}

	static void stringBufferStudy1() {
		StringBuffer sb1 = new StringBuffer("Yogesh");
		StringBuffer sb2 = new StringBuffer("Yogesh");
		System.out.println(sb1 == sb2); // both ref are diff so false
		System.out.println(sb1.equals(sb2)); // this also same using object equals so that this is also false
	}

	static void stringBufferStudy2() {
		StringBuffer sb1 = new StringBuffer("Yogesh");
		StringBuffer sb2 = new StringBuffer("Yogesh");
		System.out.println(sb1 == sb2); // both ref are diff so false
		System.out.println(sb1.equals(sb2)); // this also same using object equals so that this is also false
	}

	static void stringStudy2() {
		String s1 = new String("Yogesh");
		String s2 = "Yogesh";
		String s3 = "Yogesh";
		System.out.println(s3 == s2); // ref are diff so false
		System.out.println(s3.equals(s2)); // Using String class equals so its content comparing so true

	}

	public static void main(String[] args) {
		// stringStudy();
		// stringBufferStudy();

		stringStudy2();
		// stringBufferStudy1();
	}
}
