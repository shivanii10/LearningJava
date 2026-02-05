package BasicsOfJava;

public class B10multiDimArray2 {

	public static void main(String[] args) {
		int num[][] = new int[2][]; // known as Jagged array where column size is not same across array.
		num[0] = new int[2]; // giving size to each row
		num[1] = new int[3];

		// Assigning values and printing using length attribute
		for (int i = 0; i < num.length; i++) // num.length will give number of rows
		{
			for (int j = 0; j < num[i].length; j++) {
				num[i][j] = (int) (Math.random() * 10); // assigning
				System.out.print(num[i][j] + " ");
			}
			System.out.println();
		}

		System.out.println("---Enhanced For Loop---");
		// using enhanced for loop.. no use to length
		for (int row[] : num) {
			for (int item : row) {
				item = (int) (Math.random() * 10); // assigning
				System.out.print(item + " ");
			}
			System.out.println();
		}

		// we can create 3-D array as well: 0,0,1 -- accessibility --refer SS- 3-D array
		int nums[][] = new int[3][4]; // 2-D array
//		int nums[][]=new int [3][4][5]; // three dimensional
		int n[][][] = new int[2][][]; // Jagged 3-D array
	}

}