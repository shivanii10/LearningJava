package BasicsOfJava;

public class B4variablesScope {

	public static void main(String[] args) {
		int x = 9; // accessible inside the inner block
		System.out.println(x);
		if (x > 7) {
			int y = 89; // accessible inside the inner block, but not outside,
						// only class level exception, as we can define variables beneath methods
			System.out.println(x);
			System.out.println(y);
		}
		// System.out.println(y); // out of scope
	}
}
