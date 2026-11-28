package streams;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class _Stream {

	public static void main(String[] args) {

		List<Person> people = List.of(
				new Person("Bhala", Gender.MALE),
				new Person("Modi", Gender.MALE),
				new Person("Neha", Gender.FEMALE),
				new Person("Jaya", Gender.BINARY),
				new Person("Susma", Gender.FEMALE));

		people.stream()
				.map(person -> person.gender)
				.collect(Collectors.toSet()) // Set removes Duplicate
				.forEach(System.out::println);

		Function<? super Person, ? extends String> mapper = person -> person.name;

		Consumer<? super Integer> action = System.out::println;

		people.stream()
				.map(mapper)
				.map(String::length)
				.forEach(action);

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
