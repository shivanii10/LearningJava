package BasicsOfJava;

//extends -- Has-A relationship
// B3InheritanceChild IS-A B3InheritanceParent
// B3InheritanceChild HAS-A all the attributes of B3InheritanceParent..
// B3InheritanceChild HAS-A name, address
public class B3InheritanceChild extends B3InheritanceParent {

	boolean checklamp(boolean isOn) {
		System.out.println("Lamp is ON: " + isOn);
		return isOn;
	}

	public static void main(String[] args) {
		// B3InheritanceChild HAS-A relationship with B3InheritanceParent
		B3InheritanceParent b = new B3InheritanceChild();
		b.name("Sam");
		b.address("NewYork");

		// B3InheritanceChild TRIAL = new B3InheritanceParent();// vice versa can't be
		// done as B3InheritanceParent is parent
		// Child can be instance of Parent but Parent can't be instance of Child

		B3InheritanceChild b1 = new B3InheritanceChild(); // can access all functions of both
															// child and parent
		b1.checklamp(false);
		b1.name("Sam");
		b1.address("NewYork");

		B3InheritanceParent b2 = new B3InheritanceParent(); // only parent data
		b2.name("Sam");
		b2.address("NewYork");
	}
}
