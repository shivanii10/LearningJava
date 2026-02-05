package BasicsOfJava;

public class B4variables {

	public static void main(String[] args) {

		int age = 90; // default value for int is 0
		String name = "diana"; // default value for string is null
		B2getterSetter B = new B2getterSetter();
		B.setName(name);

		// Primitive immutable example
		System.out.println("Before: " + age);
		changeInt(age);
		System.out.println("After: " + age);

		// Referenced not immutable example
		System.out.println("Before: " + B.getName());
		changeB2(B);
		System.out.println("After: " + B.getName());

	}

	public static void changeInt(int age) {
		age = 6;
	}

	public static void changeB2(B2getterSetter B) {
		B.setName("Daisy");
	}

}
