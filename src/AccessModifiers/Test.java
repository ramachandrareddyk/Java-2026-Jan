package AccessModifiers;

public class Test {
	
	//Access modifiers
	
		//Default
		//private
		//protected
		//public
	
	//non Access Modifiers
		//static
		//final
		//abstract
	
	
	
	//Default
	int x=10;
	int y=20;
	String name="Peter";
	
	
	
	
	void m1() {
		System.out.println("This is M1");
	}
	
	void m2() {
		System.out.println("This is M2");
	}
	
	
	//private
	
	private int age=45;
	private String city="Banglore";
	
	private void t1() {
		System.out.println("T1 is private method");
	}
	
	private void t2() {
		System.out.println("T2 is private method");
	}
	
	//protected
	
	protected double price=347.9;
	protected String Collage="CBIT";
	
	protected void s1() {
		System.out.println("This is protected method S1");
	}
	
	protected void s2() {
		System.out.println("This is protected method S2");
	}
	
	//public
	
	public int fee=45000;
	public String department="Admin";
	
	public void x1() {
		System.out.println("This public method x1");
	}
	
	public void x2() {
		System.out.println("This public method x2");
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		
		System.out.println("-------Default------");
		Test t= new Test();
		System.out.println(t.name);
		t.m1();
		t.m2();
		
		System.out.println("-------Private------");
		System.out.println(t.age);
		System.out.println(t.city);
		t.t1();
		t.t2();
		
		System.out.println("-------Protected------");
		System.out.println(t.price);
		System.out.println(t.Collage);
		t.s1();
		t.s2();
		
		System.out.println("-------Public------");
		
		System.out.println(t.fee);
		System.out.println(t.department);
		t.x1();
		t.x2();
		
		
		
	}
		

}
