package BasicsOfJava.packages;

import BasicsOfJava.packages.Package1.Customer;

// now we have created two packages Package 1 and Package 2
// In both we have created Customer class
public class PackageUsage {
	
	public static void main(String[] args)
	{
		Customer c = new Customer(); // when creating object for customer we need to import any one of them, 
				                    // we can't import both..
		
		//To use both we can use below format:
		//packageName.className Obj = new constructor
		BasicsOfJava.packages.Package1.Customer c1 = new BasicsOfJava.packages.Package1.Customer();
		BasicsOfJava.packages.Package2.Customer c2 = new BasicsOfJava.packages.Package2.Customer();
	}

}
