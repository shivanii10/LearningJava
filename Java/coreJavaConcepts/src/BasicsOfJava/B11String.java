package BasicsOfJava;

public class B11String {

	public static void main(String[] args) {
		String name = new String("hello"); // String is a Java class, therefore,
											// starts will capital S, unlike other datatypes like int, float..
		String name1 = "hello"; // we can directly assign value as well
		System.out.println(name + " " + name1);
		
		// String uses heap memory, as size is variable
		// In heap, we have string Constant Pool -- it keeps string constants.
		// String are immutable... we can't change the value, address gets changed,
		// it refers to new address in string Constant Pool
		int i = 9;
		name = name + " world";
		i = i + 1;
		System.out.println(name); // value of name "hello" is there in string Constant Pool and will remain same
		// Now, since Strings are immutable, the VM can�t assign this value to name, so it creates a new String object, gives it a value �hello world�, and gives it reference name.
		System.out.println(i); // value of i changed

		// memory management
		String s1 = "Hello";
		String s2 = "Hello"; // as S1 and S2 is same,
								// so string Constant Pool will have only one "Hello"
								// so address remains same for S2

		System.out.println(name.hashCode()); // hashCode gives address
		System.out.println(name1.hashCode());
		System.out.println(s1.hashCode()); 
		System.out.println(s2.hashCode()); // values are same, as address and reference is same

	}

}
