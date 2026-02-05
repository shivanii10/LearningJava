package BasicsOfJava;

public class B5castingDataTypesTrial {
	public static void main(String[] args) {
		int i = 257;
		byte b = (byte) i; // i%256 (range of byte -128 to 127 ) -- total 256 numbers
		int i1 = 128;
		byte b1 = (byte) i1; // i%256 (range of byte -128 to 127 ) -- total 256 numbers
		int i2 = 127;
		byte b2 = (byte) i2; // remains same

		System.out.println(i);
		System.out.println(b);
		System.out.println(i1);
		System.out.println(b1);
		System.out.println(i2);
		System.out.println(b2);

	}

}
