package com.java_study.basic_stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise {

	public static void main(String[] args) {

		List<String> names = List.of("Yogesh", "Babi", "Nikita");
		Stream<String> streamOfNames = names.stream();

		String[] arr = { "Yogesh", "Babi", "Nikita" };

		Stream<String> arrStream = Arrays.stream(arr);

		Stream<String> arrStream1 = Stream.of(arr);
		
		int[] nums = {1, 2, 3, 4};
		IntStream intStream = Arrays.stream(nums);
		
		
		String upper = Stream.of("a", "b", "c")
			    .map(String::toUpperCase)
			    .sorted(Comparator.reverseOrder())
			    //.sorted((s1,s2)-> s1.compareTo(s2))
			   // .sorted((s1,s2)-> s2.compareTo(s1))
			    .collect(Collectors.joining("*"));
		
		System.out.println(upper);
		
        List<String> names1 = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

        List<String> result = names1.stream()
          //  .skip(2) // Skips "Alice" and "Bob"
        	.sorted(Comparator.reverseOrder())
        	.limit(1)
            .collect(Collectors.toList());

        System.out.println(result);
        
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        List<Integer> skippedAndDoubled = numbers.stream()
            .skip(3)                      // Skips 10, 20, 30
            .map(n -> n * 2)              // Doubles 40 and 50
            .collect(Collectors.toList());

        System.out.println(skippedAndDoubled); // Output: [80, 100]
		

	}

}
