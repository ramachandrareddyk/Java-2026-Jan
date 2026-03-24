package finalKeyWordConcept;

public class Student {
	
	
	//variables
	//Methods
	//classes
	
	final int price=45;
	
	
	public void m1() {
		//price=55;//we can't able to update/change the value
	}
	
	//we can't able to use final keyword for const
	
//	final Student() {
//		System.out.println("this final const");
//	}

	public static void main(String[] args) {
		
		int x=10;
		x=50;
		
		final int speed=100;
		
	//	speed=80;
		

	}
	
	
	public void t1() {
		System.out.println("This is t1 method");
	}
	
	final void t2() {
		System.out.println("This is t2 final method");
	}
	
	//we can overload the final method
	
	//we can't override the final method
	void t2(int x) {
		System.out.println("This overloded method");
	}

}
