package functionalInterface;

import java.util.function.BiFunction;
import java.util.function.Function;
// By Inlining -->Function<Integer, Integer> andThen = (Integer t) ->

public class _Function {
	public static void main(String[] args) {
		int increment = increment(1);
		System.out.println(increment);

		int increment2 = incrementByOne.apply(1);
		System.out.println("functional style way - " + increment2);

		int multiply = multiplyBy10Function.apply(increment2);
		// Objects.requireNonNull(multiplyBy10Function);

		// Function<T,R> takes one argument and produces result
		Function<Integer, Integer> addBy1AndThenMultiplyBy10 = incrementByOne.andThen(multiplyBy10Function);

		System.out.println(addBy1AndThenMultiplyBy10.apply(1));

		// multiplyBy10Function.apply(incrementByOne.apply(t));

		incrementByOneAndMultiply(4, 100);
		System.out.println(incrementByOneAndMultiply(4, 100));

		// BiFunction<T,U,R> --> takes two argument(T,U) and produces R result.
		System.out.println("BiFunction");
		System.out.println(incrementByOneAndMultiplyByFunction.apply(4, 100)

		);

	}

	static Function<Integer, Integer> incrementByOne = number -> number + 1;

	static Function<Integer, Integer> multiplyBy10Function = num -> num * 10;

	static BiFunction<Integer, Integer, Integer> incrementByOneAndMultiplyByFunction = (num1, num2) -> (num1 + 1)
			* num2;

	static int incrementByOneAndMultiply(int number, int numToMultiplyBy) {
		return (number + 1) * numToMultiplyBy;
	}

	static int increment(int number) {
		return number + 1;
	}
}
