public class Lamp {
    private boolean isOn = true;

    int sum(int a,int b) {
		return (a+b);
    }
	
	double sum(double a,double b) {
		return (a+b);
    }
	
	boolean checklamp(boolean isOn)
	{
        System.out.println("Lamp is ON: " + this.isOn);
		return isOn;
	}
	
	
    public static void main(String[] args) {
        //class_name obj_name = new keyword followed by constructor : declaration, instantiation, initialization
        Lamp led = new Lamp();
		
		boolean bool1 = led.checklamp(false);
        int c = led.sum(5,6);
		double d = led.sum(22.8,34.9);
		int e = led.sum(12,34);
		boolean bool = led.checklamp(true);
		
		System.out.println("Sum "+ c +" " +d+" "+ e);
		System.out.println("Lamp "+ bool +" " +bool1);
		
    }
}