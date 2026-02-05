package BasicsOfJava;

// refer SS; B5defaultValuesClass
public class B5defaultValuesClass {
	private int y;
	private short date;
	private long year;
	private char day;
	private boolean s;
	private float temp1;
	private double test;

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public short getDate() {
		return date;
	}

	public void setDate(short date) {
		this.date = date;
	}

	public long getYear() {
		return year;
	}

	public void setYear(long year) {
		this.year = year;
	}

	public char getDay() {
		return day;
	}

	public void setDay(char day) {
		this.day = day;
	}

	public boolean isS() {
		return s;
	}

	public void setS(boolean s) {
		this.s = s;
	}

	public float getTemp1() {
		return temp1;
	}

	public void setTemp1(float temp1) {
		this.temp1 = temp1;
	}

	public double getTest() {
		return test;
	}

	public void setTest(double test) {
		this.test = test;
	}

	public static void main(String[] args) {
		B5defaultValuesClass b = new B5defaultValuesClass();
		System.out.println("int: " + b.getY());
		System.out.println("Short: " + b.getDate());
		System.out.println("long: " + b.getYear());
		System.out.println("char: " + b.getDay());
		System.out.println("bool:" + b.isS());
		System.out.println("float: " + b.getTemp1());
		System.out.println("double: " + b.getTest());
	}

}
