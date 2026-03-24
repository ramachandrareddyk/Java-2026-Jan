package AccessModifiers_1;

import AccessModifiers.Test;

public class Employee {

	public static void main(String[] args) {

		Test t = new Test();

//		System.out.println(t.name);
//		
//		t.m1();
//		t.m2();

//		System.out.println(t.age);
//		System.out.println(t.city);
//		t.t1();
//		t.t2();

		System.out.println("-------Protected------");
//		System.out.println(t.price);
//		System.out.println(t.Collage);
//		t.s1();
//		t.s2();

		System.out.println("-------Public------");

		System.out.println(t.fee);
		System.out.println(t.department);
		t.x1();
		t.x2();

	}

}
