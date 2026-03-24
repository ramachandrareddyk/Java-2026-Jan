package AccessModifiers_1;

import AccessModifiers.Test;

public class Student extends Test {

	public static void main(String[] args) {

		Student s = new Student();

//		System.out.println(s.name);
//		
//		s.m1();
//		s.m2();

//		System.out.println(s.age);
//		System.out.println(s.city);
//		s.t1();
//		s.t2();

		System.out.println("-------Protected------");
		System.out.println(s.price);
		System.out.println(s.Collage);
		s.s1();
		s.s2();

		System.out.println("-------Public------");

		System.out.println(s.fee);
		System.out.println(s.department);
		s.x1();
		s.x2();
	}

}
