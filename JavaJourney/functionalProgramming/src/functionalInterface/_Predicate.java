package functionalInterface;

import java.util.function.Predicate;

public class _Predicate {
	public static void main(String[] args) {
		System.out.println(isValidPhoneNumber("98670000"));
		System.out.println(isValidPhoneNumber("98670067"));

		System.out.println("Predicate Implementation");
		System.out.println(isValidPhoneNumberPredicate.test("98670067"));
		System.out.println(isValidPhoneNumberPredicate.test("98670000"));

		// How to use multiple testPredicte
		System.out.println(isValidPhoneNumberPredicate.and(containNumber3).test("9887865300"));
	}

	// Normal Boolean Method
	static boolean isValidPhoneNumber(String phone) {
		return phone.startsWith("98") && phone.endsWith("00");
	}

	// Predicate Implementation
	static Predicate<String> isValidPhoneNumberPredicate = phone -> phone.startsWith("98") && phone.endsWith("00");

	static Predicate<String> containNumber3 = phone -> phone.contains("3");
}
