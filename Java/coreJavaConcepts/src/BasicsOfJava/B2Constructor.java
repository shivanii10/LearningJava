package BasicsOfJava;

import java.util.List;

//Constructor don't have return type but methods have return type.
public class B2Constructor {
	
	private String name;
	private List<String> interests;

	public B2Constructor()
	{
		
	}
	
	//Getter and setters --next topic
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getInterests() {
		return interests;
	}

	public void setInterests(List<String> interests) {
		this.interests = interests;
	}

	//parameterized constructor
	public B2Constructor(String name, List<String> interests)
	{
		this.name=name;
		this.interests=interests;
	}
	
	public void returnNameInterersts(String name, List<String> interests) {
		System.out.println(name + " loves " + interests);
	}
	
	public static void main(String[] args)
	{
		
	}

}
