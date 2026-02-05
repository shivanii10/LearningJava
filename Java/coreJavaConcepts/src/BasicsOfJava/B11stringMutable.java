package BasicsOfJava;

public class B11stringMutable {
	
	// We have StringBuffer and StringBuilder which are mutable in java.
	// both are same, only one difference StringBuffer is thread safe where as StringBuilder is not thread safe, will talk about it later.
	
	public static void main(String[] args) 
	{
		StringBuffer sb= new StringBuffer("Shivani");
		System.out.println(sb.length()); // count of character
		System.out.println(sb.capacity()); // space -- how much it can accommodate (16+5)
		                                  // 16 is buffer space.. always has it .. so that no need to re-locate 
		sb.append(" and");
		System.out.println(sb);
		
//		String str=sb.toString();
		
		sb.deleteCharAt(2);
		sb.insert(0,"Java");
		sb.insert(6,"java");
		sb.setLength(30); // it will add blank space if character length is less than 30
		sb.ensureCapacity(100); // ensure min capacity as 100
		
		System.out.println(sb);
	
	}

}
