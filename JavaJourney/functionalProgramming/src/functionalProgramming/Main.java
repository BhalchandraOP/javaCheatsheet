package functionalProgramming;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main implements personPredicate {
	public static void main(String[] args) {
		List<Person> people = List.of(new Person("Bhala", Gender.MALE), new Person("Modi", Gender.MALE),
				new Person("Neha", Gender.FEMALE), new Person("Jaya", Gender.BINARY),
				new Person("Susma", Gender.FEMALE));

		System.out.println("//Imperative Approach");
		// Imperative Approach
		List<Person> females = new ArrayList<>();

		for (Person person : people) {
			if (Gender.FEMALE.equals(person.gender)) {
				females.add(person);
			}
		}
		for (Person female : females) {
			System.out.println(female);
		}

		System.out.println("// Declarative Approach");
		// Declarative Approach

		Predicate<? super Person> predicate = person -> Gender.FEMALE.equals(person.gender);

		List<Person> females2 = people.stream().filter(predicate).collect(Collectors.toList());
		// ^^ Above i have used extract variable method and made a local variable!

		females2.forEach(System.out::println);
	}

	static class Person {
		private final String name;
		private final Gender gender;

		@Override
		public String toString() {
			return "Person [name=" + name + ", gender=" + gender + "]";
		}

		public Person(String name, Gender gender) {
			this.name = name;
			this.gender = gender;
		}

	}

	enum Gender {
		MALE, FEMALE, BINARY;
	}

}
