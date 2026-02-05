package BasicsOfJava;

// refer SS for up-casting and down-casting
public class B5castingDataTypes {
	public static void main(String[] args) {
		int i = 78;
		float f = 78F;
		long l = (int) i; // casting -- explicitly changing data type
		int a = 97, b = 65, c=109;
		b=a; // conversion -- implicitly changing data
		char alpha = (char) a; // convert to ASCII value
		char har = (char) c; // convert to ASCII value

		System.out.println(i + f + l + a + alpha);
		System.out.println(alpha);
		System.out.println(har);

	}

}
