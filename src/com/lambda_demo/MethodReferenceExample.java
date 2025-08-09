package com.lambda_demo;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;

class StringUtils {

	public static Integer lengthCal(String input) {
		return input.length();
	}

	public static String upperCase(String input) {
		return input.toUpperCase();
	}

	public static void printName(String name) {
		System.out.println(name);
	}

	public static String lowerCase(String input) {
		return input.toLowerCase();
	}

	public String addExclamation(String input) {
		return input + "!";
	}
	
	public static String addExclamationRef(StringUtils ut ,String input) {
		System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
		ut.printName(input);
		System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
		
		return input + "!";
	}

	public boolean compare(String s1, String s2) {
		return s1.equalsIgnoreCase(s2);
	}

	// Constructor for demo
	public StringUtils() {
		System.out.println("StringUtils constructor called");
	}

	public StringUtils(String name) {
		System.out.println(name + " StringUtils constructor called");
	}
}

public class MethodReferenceExample {
	public static void main(String[] args) {

		// 1. Static Method Reference
		Function<String, Integer> parser = StringUtils::lengthCal;
		Function<String, String> toUpper = StringUtils::upperCase;
		Function<String, String> toLower = StringUtils::lowerCase;

		System.out.println(parser.andThen(x -> x * x).apply("Hello")); // 5
		System.out.println(toUpper.apply("Java 8")); // JAVA 8
		System.out.println(toLower.apply("Java 8")); // java 8

		// 2. Instance Method Reference (using instance)
		StringUtils utils = new StringUtils();
		Function<String, String> addExcl = utils::addExclamation;
		System.out.println(addExcl.apply("Nice")); // Nice!

		// 3. Instance Method Reference (via class name, for BiFunction)
		BiFunction<StringUtils, String, String> addExcl2 = StringUtils::addExclamationRef;
		System.out.println(addExcl2.apply(utils, "Cool")); // Cool!

		BiFunction<String, String, Boolean> compare = utils::compare;

		System.out.println(compare.apply("Yogesh", "Yogesh"));

		// This won't work unless `compare` is static. So use instance version:
		BiFunction<String, String, Boolean> compareIgnoreCase = utils::compare;
		System.out.println(compareIgnoreCase.apply("java", "JAVA")); // true

		List<String> data = List.of("Java", "Python", "Go");
		data.forEach(StringUtils::printName);

		// 4. Constructor Reference
		Supplier<StringUtils> constructorRef = StringUtils::new;
		StringUtils newInstance = constructorRef.get(); // prints constructor message

		Consumer<String> consParam = StringUtils::new;
		consParam.accept("Babi");

	}
}
