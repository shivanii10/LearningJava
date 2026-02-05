package BasicsOfJava;

class Calculator {
	int num = 5; // heap

	public int add(int n1, int n2) // heap
	{
		System.out.println(num);
		return n1 + n2;
	}
}

public class B8classesDifferentAddress {
	public static void main(String[] args) {
		int data = 10; // goes to stack
		Calculator obj = new Calculator(); // obj is in stack but the address is in heap to call add()
		Calculator obj1 = new Calculator(); // stack and then heap
		int r1 = obj.add(3, 4); // r1 will be in stack
		obj.num = 8; // each obj has different address, so change in obj will not affect obj1

		System.out.println(obj.num);
		System.out.println(obj1.num);
	}
}
