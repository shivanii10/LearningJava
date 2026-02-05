package BasicsOfJava;

public class B7loops {
	public static void main(String[] args) {

		// FOR LOOP
		// repeat 0 to 9, until condition is true (i<10), i++, incrementing i, DEFINITE
		// TIMES
		for (int i = 0; i < 2; i++) {
			System.out.println("FOR LOOP: "+i);
		}

		// WHILE LOOP
		// until condition is true (i<10), i++, incrementing i, INDEFINITE TIMES
		int i = 18;
		while (i > 20) // condition is false, no execution
		{
			System.out.println("FALSE WHILE LOOP: "+i);
		}
		while (i < 20) // condition is true, infinite loop as 15<20, 15 will always be smaller than 20
		{
			System.out.println("INFINITE WHILE LOOP: "+i);
			break;
		}
		while (i <= 20) // condition is true, infinite loop as 15<20, 15 will always be smaller than 20
		{
			System.out.println("FINITE WHILE LOOP: "+i);
			i++;
		}
		System.out.println("OUTSIDE FINITE WHILE LOOP: " + i);
		
		// DO WHILE -- EXIT CONTROL: If condition is false, then also execute once.
		int j = 18;
		do
		{
			System.out.println("INSIDE DO LOOP, False: "+j);
		}while (j > 20); // condition is false, 18 is smaller than 20
		
		j = 18;
		do
		{
			System.out.println("INSIDE DO LOOP, True: "+j);
			j++;
		}while (j < 20); // condition is true, 18 is smaller than 20

	}

}
