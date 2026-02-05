package BasicsOfJava;

/*
 * Naming convention: alphabet, _, $, no reserved keywords, case-sensitive
 * 1 byte = 8 bits
 * Primitive Datatypes: byte, short, int, long, float, double, char, boolean
 * sizes in byte      :  1      2     4     8     4      8       2      0
 * sizes in bits      :  8      16    32    64    32     64      16     1 bit
 * range : refer SS: B5dataTypes
 * 
 * LITERAL: represents fixed value in java: int count; -- literal of type int
 *                                          count=0  ; assign value to literal
 */
public class B5dataTypes {

	public static void main(String[] args) {
		int x = 9, y;
		System.out.println(x);
		y = 90;
		short date = 9;
		int month = 6;
		long year = 2000;
		char day = 'T';
		boolean s = true;
		float temp1 = 90.9F; // need to add F to tell java that it's float value as
		float temp2 = 90.9f; // by default java tries to change the decimal value to double to have
								// precision.
		double test = 90.9;
		System.out.println(y);
		System.out.println(day + ": " + date + month + year);// values are displayed as string concatenation
		System.out.println(s + " " + temp1 * temp2 + test);// / values are displayed as string concatenation

		// SS attached for Java defaults and suffix like F,f for float-- preferred is
		// upper-case
	}

}
