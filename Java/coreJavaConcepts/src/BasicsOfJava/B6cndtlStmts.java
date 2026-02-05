package BasicsOfJava;

public class B6cndtlStmts {

	public static void main(String[] args) {
		int i = 4, j = 990;

		// IF - ELSE BLOCK
		if (i < j) {
			System.out.println("IF: " + (i < j));
		} else if (i > j)
			System.out.println("ELSE IF: " + (i > j)); // if there is single statement in block
														// {} are not needed
		else
			System.out.println("ELSE: " + (i == j));

		// TERNARY operator
		int result = i > j ? i : j;
		System.out.println(result);

		// SWITCH case
		switch (i) {
		case 1:
			System.out.println("One");
			break; // come out of the block
		case 2:
			System.out.println("Two");
			break;
		case 3:
			System.out.println("Three");
			break;
		default:
			System.out.println("default");
			break;
		case 4:
			System.out.println("Four");

		}
	}

}
