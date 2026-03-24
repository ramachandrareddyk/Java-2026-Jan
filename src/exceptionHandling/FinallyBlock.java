package exceptionHandling;

public class FinallyBlock {

	public static void main(String[] args) {
	
		
		System.out.println("A");
		System.out.println("B");
		
		try {
			int i=9/0;
		}catch(ArithmeticException e) {
			System.out.println("AE is Coming....");
		}finally {
			System.out.println("Im in finally block");
		}
		
		System.out.println("Bye...");
	}
	
	//use case
	
	
	//1. make DB connection username, password, ip/port
	//2. hit SQL query
	//3. get result from DB
	//4. Display data in UI
	
	//finally {
	//close the DB connection
	//}

}
