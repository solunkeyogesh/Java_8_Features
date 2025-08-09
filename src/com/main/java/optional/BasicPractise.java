package com.main.java.optional;

import java.util.Optional;

public class BasicPractise {

	public static <T> void ifPresentOrElse(Optional<T> optional, java.util.function.Consumer<T> action,
			Runnable emptyAction) {
		if (optional.isPresent()) {
			action.accept(optional.get());
		} else {
			emptyAction.run();
		}
	}

	public static void main(String[] args) {

		Optional<String> name = Optional.of("Yogesh");

		Optional<String> opt = Optional.ofNullable(null);

		name.ifPresentOrElse(n -> System.out.println("Name: " + n), () -> System.out.println("Name not found"));

		name.ifPresent(System.out::println);

		String s1 = name.orElseGet(() -> new String("Yogi"));
		String s2 = opt.orElseGet(() -> new String("Yogi"));

		System.out.println(" s1 " + s1 + " s2 " + s2);

		try {

			String df = "Default";

			String n = name.orElse(df);

			String n1 = name.orElseThrow(() -> new RuntimeException("Name not found"));

		} catch (Exception e) {
			System.out.println("orElseThrow: " + e.getMessage());
		}

		ifPresentOrElse(name, val -> System.out.println("Value is: " + val),
				() -> System.out.println("No value present"));

	}

}
