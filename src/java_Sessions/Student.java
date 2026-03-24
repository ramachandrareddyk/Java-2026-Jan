package java_Sessions;

import java.util.Arrays;

public class Student {
	
	String name;
	int Class;
	String subjects[];

	public static void main(String[] args) {
	
		Student s1= new Student();
		s1.name="Shiva";
		s1.Class=5;
		s1.subjects= new String[5];
		
		s1.subjects[0]="Java";
		s1.subjects[1]="python";
		s1.subjects[2]="C#";
		s1.subjects[3]="PHP";
		s1.subjects[4]="Ruby";
		
		System.out.println(s1.name);
		System.out.println(s1.Class);
		
		System.out.println(Arrays.toString(s1.subjects));
		
		

	}

}
