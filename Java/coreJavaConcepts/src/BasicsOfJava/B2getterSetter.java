package BasicsOfJava;

import java.util.Arrays;
import java.util.List;

// Getter Setter are created to access fields outside class, it makes data secure 
public class B2getterSetter {
	private String name;
	private List<String> interests;

	public void returnNameInterersts(String name, List<String> interests) {
		System.out.println(name + " loves " + interests);
	}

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

	public static void main(String[] args) {
		B2getterSetter b = new B2getterSetter();
		b.returnNameInterersts("Mona", Arrays.asList("dancing"));
		b.setName("Isha");
		b.setInterests(Arrays.asList("coding"));
		System.out.println(b.getName() + " loves " + b.getInterests().get(0));

	}
}
