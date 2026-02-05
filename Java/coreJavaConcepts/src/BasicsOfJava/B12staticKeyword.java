package BasicsOfJava;

class Fruits {
	int cost;
	static String name; // static variable

	public void show() {
		System.out.println("Cost of " + name + " is " + cost);
	}

	// static method
	public static void show1() {
		System.out.println("In static method of Fruit: " + name);
		// System.out.println("Cost of " + name + " is " + cost); // gives error
	}

	// static block
	static {
		name = "Mango";
		System.out.println("in static block");
	}

	void Fruits() {
		cost = 10;
//		name="Phone"; // as it is static, no need to define everytime, so kept it in static block
		System.out.println("in constructor");
	}
}

public class B12staticKeyword {
	public static void main(String[] args) {
		Fruits m1 = new Fruits();
		Fruits m2 = new Fruits();
		Fruits m3 = new Fruits();
		m1.cost = 1200;
		m1.name = "Apple"; // as name is static it should be called by class_name.. preferable.
		m1.show();
		m2.cost = 1700;
		Fruits.name = "Papaya"; // using class_name
		m2.name = "Mango";
		m2.show();
		m1.show(); // again printing m1 values, as name of m1 will be impacted because of static
		m3.show(); // if no values assigned will use values from constructor

		// Class.forName("Fruits"); // only for laoding class

		Fruits.show1(); // static methods can be accessed with class_name.

	}

}
