package BasicsOfJava;

public class B1passArgInmainMethod {
	
	// if will run normally index out of bound error will come.. to pass input compile 
	// and then while running need to pass parameter : java B1passArgInmainMethod train
	// train is the args-- argument .. we can give variable instead of args .. x, y...
	
	
	//Screenshot attached
	
	public static void main(String[] x) // this is also correct
	{
		System.out.println("Hello "+x[0]);
	}
	
//	public static void main(String[] args)
//	{
//		System.out.println("Hello "+args[0]);
//	}

}
