package stringManipulation;

public class StringConcept {

	public static void main(String[] args) {
		//String is sequence of characters/group of characters
		
		//1. By using literal
		//2. By using new key word
		
		//	//1. By using literal

		String s="Welcome";
		
		String s1="Welcome";
		
		System.out.println(s+" "+s1);
		
		//2. By using new key word
		
		String str=new String("Welcome");
		//it going to create 2 objects
		//Welcome: create one object in SCP
		//new String("Welcome") : Create string object in heap memory
	}

}
