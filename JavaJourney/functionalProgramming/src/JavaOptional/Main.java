package JavaOptional;

import java.util.Optional;

public class Main {
	public static void main(String[] args) {
		// Optional Operations
		Optional<String> hello = Optional.ofNullable(null);

		System.out.println(hello.isPresent());
		System.out.println(hello.isEmpty());

		String orElse = hello.map(String::toUpperCase)
				.orElseGet(() -> {
					// ..extra computation to retrieve the value
					return "world";
				});

		System.out.println(orElse);

		// Handling nullable java POJOs (Plain old java Objects)

		Person people = new Person("Bhala", "java@gmail.com");

		System.out.println(
				people.getEmail()
						.map(String::toLowerCase)
						.orElse("email not provided"));

//		Unwrapping Optional
		if (people.getEmail()
				.isPresent()) {
			String mail = people.getEmail()
					.get()
					.toLowerCase();
			System.out.println(mail);

		} else {
			System.out.println("email not provided");
		}
	}
}

class Person {
	public Person(String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}

	private final String name;
	private final String email;

	public String getName() {
		return name;
	}

	public Optional<String> getEmail() {
		return Optional.ofNullable(email);
	}

}
