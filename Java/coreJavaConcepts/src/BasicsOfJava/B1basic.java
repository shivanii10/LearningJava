package BasicsOfJava;

// Class is a blueprint of a object.
// follow camelCase

// there can only be one public class in a file.
// we can have multiple classes.. but public class will be only one.
public class B1basic {
	private boolean isOn = true;

	int sum(int a, int b) {
		return (a + b);
	}

	double sum(double a, double b) {
		return (a + b);
	}

	boolean checklamp(boolean isOn) {
		System.out.println("Lamp is ON: " + this.isOn);
		return isOn;
	}

	public static void main(String[] args) {
		// class_name obj_name = new keyword followed by constructor : declaration,
		// instantiation, initialization
		B1basic led = new B1basic();

		boolean bool1 = led.checklamp(false);
		double d = led.sum(22.8, 34.9);
		int e = led.sum(12, 34);
		boolean bool = led.checklamp(true);

		System.out.println("Sum " + d + " " + e);
		System.out.println("Lamp " + bool + " " + bool1);

	}
}