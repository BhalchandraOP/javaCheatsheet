package functionalInterface;

import java.util.List;
import java.util.function.Supplier;

public class _Supplier {
	public static void main(String[] args) {

		System.out.println(DBConnectionURL());

		System.out.println(DBConnectionURLSupplier.get());
	}

	static String DBConnectionURL() {
		return "jdbc://localhost:8355/user";
	}

	static Supplier<List<String>> DBConnectionURLSupplier = () -> List.of("jdbc://localhost:8355/user",
			"jdbc://localhost:8355/customer");
}
