package BasicsOfJava;

public class B4variableRelOperations {

	public static void main(String[] args) {
		int i = 257, j = 990;
		double d =990;
		boolean result = i != j; // In relational operation result will always be boolean
		System.out.println(result);
		
		result = i>j;
		System.out.println(result);
		
		result = i<j;
		System.out.println(result);
		
		result = j==d; // checks only value not datatype
		System.out.println("Equal: "+result);
		
		result = i>=j;
		System.out.println(result);
		
		result = i<=j;
		System.out.println(result);

	}

}
