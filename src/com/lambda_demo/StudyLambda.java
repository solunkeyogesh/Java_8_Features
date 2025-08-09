package com.lambda_demo;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StudyLambda {

	public static void main(String[] args) {

		MyFunction<String> greet = (x) -> System.out.println("Hello! " + x);
		greet.sayHello("ds");

		greet.show();

		Function<String, String> fun = x -> "Hi ".concat(x);

		BiFunction<Integer, Integer, Integer> bf = (a, b) -> a + b;

		// Function<Integer, String> resultString = x -> x.toString() +" String ";

		System.out.println(bf.andThen(x -> x.toString() + " String ").andThen(x -> x.toLowerCase()).apply(10, 20));

		NoParam<Integer, Integer> np = (x) -> x * x;

		System.out.println(np.print(10));

		Consumer<String> c1 = x -> System.out.println(x);

		Function<Integer, Function<Integer, Integer>> adder = x -> y -> x + y;
		System.out.println(adder.apply(5).apply(3)); // prints 8

		List<String> list = Arrays.asList("a", "b", "c");
		list.forEach(c1);

		String res = fun.apply("Yogesh");
		System.out.println(res);

		Function<Integer, Integer> add = x -> x + 3;
		Function<Integer, Integer> square = x -> x * x;

		int result = square.compose(add).apply(2); // (2 + 3)^2 = 25
		System.out.println(result); // Output: 25 

		Runnable runn = () -> System.out.println("Hi Run");
		runn.run();
		Function<String, String> fun1 = s -> s.trim();
		Function<String, String> fun2 = s -> s.toUpperCase();

		System.out.println(fun2.compose(fun1).andThen(x -> x.toUpperCase()).apply("       Hi world!     "));

		List<String> names = Arrays.asList("java", "python", "golang");
		List<String> upper = names.stream().map(s -> s.toUpperCase()) // Function<String, String>
				.collect(Collectors.toList());
		System.out.println(upper); // [JAVA, PYTHON, GOLANG]

		BiFunction<Integer, Integer, Integer> fun4 = (x, y) -> {
			int adds = x + y;
			return adds * 2;
		};

	}

}
