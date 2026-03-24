package exceptionHandling;

public class ThrowKeyword {
	
	//throw keyword we will use to write user define exceptions
	//custom exceptions
	
	//dif b/w Throws and Throw
	
	//Throws: we will use to pass the exception one method to another method
	//Throw:we will use to write user define exceptions

	public static void main(String[] args) {
		String data= null;
		
		if(data==null) {
			
			throw new RuntimeException("=====DATA NOT FOUND IN EXCEL FILE=====");
		}
		
		System.out.println("Bye...");

	}

}
