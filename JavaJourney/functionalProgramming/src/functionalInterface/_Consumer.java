package functionalInterface;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class _Consumer {

	public static void main(String[] args) {
		// Normal java Function
		System.out.println("Normal java Function");
		greetCustomer(new Customer("Maria", "8282"));

		// Consumer Functional Interface
		System.out.println("Consumer Functional Interface");
		greetCustomerConsumer.accept(new Customer("Maria", "8282"));

		// BiConsumer
		System.out.println("BiConsumer");
		greetCustomerConsumerV2.accept(new Customer("Rana", "8355"), true);
		greetCustomerConsumerV2.accept(new Customer("Roma", "8282"), false);

	}

	// BiConsumer Implementation
	static BiConsumer<Customer, Boolean> greetCustomerConsumerV2 = (customer, showNum) -> System.out.println("Hello"
			+ " " + customer.name + ", thanks for registering phone number " + (showNum ? customer.number : "*****"));

	// Consumer Implementation
	static Consumer<Customer> greetCustomerConsumer = customer -> System.out
			.println("Hello" + " " + customer.name + ", thanks for registering phone number " + customer.number);

	// Normal Void Function
	static void greetCustomer(Customer customer) {
		System.out.println("Hello" + " " + customer.name + ", thanks for registering phone number " + customer.number);
	}

	static class Customer {
		private final String name;
		private final String number;

		Customer(String name, String number) {
			this.name = name;
			this.number = number;
		}

	}
}
