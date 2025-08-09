package com.java8.stream_api;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAllScenarios {
	public static void main(String[] args) {
		List<Person> people = Arrays.asList(new Person("Bob", 13, "Male"), new Person("Alice", 30, "Female"),
				new Person("Charlie", 25, "Male"), new Person("Diana", 27, "Female"), new Person("Eve", 22, "Female"));

		people.stream().filter(x -> x.age() > 25).forEach(System.out::println);

		List<NameAge> names = people.stream().filter(g -> g.gender().equals("Male"))
				.map(p -> new NameAge(p.name(), p.age())).collect(Collectors.toList());
		names.forEach(System.out::println);

		List<Person> females = people.stream().filter(p -> p.gender().equals("Female")).collect(Collectors.toList());
		System.out.println(females.toString());

		List<String> p_names = people.stream().map(p -> p.name()).collect(Collectors.toList());
		System.out.println(p_names.toString());

		int totalAge = people.stream().filter(p -> p.gender().equals("Female")).mapToInt(x -> x.age()).sum();
		System.out.println(totalAge);

		double average = people.stream().filter(x -> x.gender().equals("Male")).mapToInt(p -> p.age()).average()
				.orElse(0);
		System.out.println(average);

		Person first = people.stream().filter(x -> x.age() > 25).findFirst().orElse(null);
		System.out.println(first.toString());

		boolean hasMinor = people.stream().anyMatch(p -> p.age() < 18);

		System.out.println(hasMinor);
		boolean allAdults = people.stream().allMatch(p -> p.age() >= 18);
		System.out.println(allAdults);

		Map<String, List<Person>> groupByGender = people.stream().collect(Collectors.groupingBy(x -> x.gender()));

		groupByGender.forEach((gender, persons) -> {
			System.out.println("Gender: " + gender);
			persons.forEach(p -> System.out.println(" " + p));
		});

		List<Person> sortByAge = people.stream().sorted(Comparator.comparingInt(Person::age))
				.collect(Collectors.toList());

		System.out.println(sortByAge);

		List<String> sortedByGender = people.stream().filter(x -> x.gender().equals("Female")).map(Person::name)
				.sorted().toList();
		System.out.println(sortedByGender);

		List<String> distinctGenders = people.stream().map(Person::gender).distinct().collect(Collectors.toList());
		System.out.println(distinctGenders);

		Long femaleCount = people.stream().filter(x -> x.gender().equals("Female")).count();
		System.out.println(femaleCount);

		List<Person> top2 = people.stream().limit(2).collect(Collectors.toList());

		System.out.println(top2);
		List<Person> skip2 = people.stream().skip(2).collect(Collectors.toList());

		System.out.println(skip2);

		String joinedNames = people.stream().map(Person::name).collect(Collectors.joining(", "));
		System.out.println(joinedNames);

		Map<Boolean, List<Person>> partitionedByAge = people.stream()
				.collect(Collectors.partitioningBy(p -> p.age() >= 25));

		System.out.println(partitionedByAge);

		int sumAges = people.stream().map(Person::age).reduce(0, Integer::sum);

		System.out.println(sumAges);

	}
}
