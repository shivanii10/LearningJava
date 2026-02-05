package BasicsOfJava;

public class B10multiDimArray {

	public static void main(String[] args) {
		int n[][] = new int[3][4]; // [row][column]

		// printing default array
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print(n[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("---Random value---");
		
		// assigning random values to 2-D array
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				n[i][j] = (int) (Math.random() * 10);// by default Math.random() gives
				                                     // numbers <1, in double format.
				System.out.print(n[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println("---Enhanced For Loop---");
		
		//printing array using enhanced for loop -- no need to know size of array
		for(int row[]: n)
		{
			for(int column: row )
			{
			System.out.print(column+" ");
			}
//			System.out.print(row[0]+ " "+ row[1]+ " "+ row[2]+ " "+ row[3]);
			System.out.println();
		}
	}

}
