package exceptionHandling;

public class ThrowsKeyWord {
	
	//using throws keyword we can pass the exception one method to another method

	public static void main(String[] args) throws ArithmeticException{
		ThrowsKeyWord t= new ThrowsKeyWord();
		
		t.t1();
		

	}
	
	public void t1() throws ArithmeticException{
		System.out.println("Ths is t1");
		t2();
	}
	public void t2() throws ArithmeticException{
		System.out.println("Ths is t2");
		t3();
	}
	public void t3() throws ArithmeticException{
		System.out.println("Ths is t3");
		
		t4();
	}
	public void t4() throws ArithmeticException{
		System.out.println("Ths is t4");
		
		t5();
	}
	public void t5() throws ArithmeticException{

		int i=9/0;//AE
		
		System.out.println("Ths is t5");
		
	}

}
