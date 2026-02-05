package BasicsOfJava;

public class B4variableArthOperations {

	public static void main(String[] args) {
		int i = 257;
		// all the below are same
		i =i+1;
		System.out.println(i);
		i+=1; // shortcut of i + 1
		System.out.println(i);
		i++; // post-increment
		System.out.println(i);
		++i; // pre-increment
		System.out.println(i);
		
		//But in operations results are different
		int result = ++i; // became 262 pre-increment(increment and use)
		int result1 = i++; //post-increment(use then increment)
		System.out.println(result); // printed 262
		System.out.println(result1);
		
	}

}
