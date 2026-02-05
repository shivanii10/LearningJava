package BasicsOfJava;

public class B9arrays {

	int i = 5;
	int j = 6;
	int k = 7;
	int num[] = { 5, 6, 7 }; // all in a same variable, easily accessible
	int num1[] = new int[4]; // array of size 4, not sure on values, by default value is 0
	
	public static void main(String[] args)
	{
		B9arrays b = new B9arrays();
		System.out.println("values: "+b.i+" "+b.j+" "+b.k);
		System.out.println("num: "+b.num); // prints address of array
		System.out.println("num[0]: "+b.num[0]);
		b.num1[1]=78;
		System.out.println("Default num1[0]: "+b.num1[0]);
		System.out.println("num1[1]: "+b.num1[1]);
		
		//printing all values
		b.num1[1]=10; b.num1[0]=0; b.num1[2]=20; b.num1[3]=30;
		for(int i =0;i<b.num1.length;i++)
		{
			System.out.println(i+" index: "+b.num1[i]);
		}
	}
}
