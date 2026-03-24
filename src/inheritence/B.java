package inheritence;

public class B extends A{
	
	public static void main(String[] args) {
		B b= new B();
		
		b.name="Tom";
		b.m1();
		
		b.t1();
	}
	
	public void t1() {
		System.out.println("B----T1");
	}

}
