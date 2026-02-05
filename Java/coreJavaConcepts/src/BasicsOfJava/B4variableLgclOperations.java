package BasicsOfJava;

public class B4variableLgclOperations {
	
	public static void main(String[] args) {
		int i = 257, j = 990;
		boolean result;
		
		result = (i>j) || (i<j) ; // OR [|,||] Operation (if any one is true then result is true)
		System.out.println("OR: "+result);
		
		result = i>=j && i>j; //AND [&, &&] Operation(if any one is false then result is false)
		System.out.println("AND: "+result);
		
		result = i!=j;
		System.out.println(result);
		System.out.println("NOT: "+!result); // reverse the output
		
		/*
		 * SHORT CIRCUIT
		 * AND: If first condition is false, result will be false, no need to check second condition.
		 * OR:  If first condition is true, result will be true, no need to check second condition.
		 */

	}

}
