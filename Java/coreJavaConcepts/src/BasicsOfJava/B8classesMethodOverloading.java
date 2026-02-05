package BasicsOfJava;

// Method overloading, same method name but different parameter 
class calc {

	public int add(int n1, int n2) {
		System.out.println("Indside (int,int)");
		return n1+n2;
	}
	
	public int add(int n1, int n2, int n3) {
		System.out.println("Indside (int,int,int)");
		return n1+n2+n3;
	}
	
	public double add(double n1, int n2, int n3) {
		System.out.println("Indside (double,int,int)");
		return n1+n2+n3;
	}

}

public class B8classesMethodOverloading {

	public static void main(String[] args) {
		calc c = new calc();
		c.add(7, 8); // function is called but we are printing result anywhere
		System.out.println(c.add(9, 8));
		System.out.println(c.add(9, 8, 9));
		System.out.println(c.add(11, 8, 9));
		System.out.println(c.add(11.9, 8, 9));
	}

}
