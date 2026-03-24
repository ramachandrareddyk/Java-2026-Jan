package java_Sessions;

public class MainMethodOverLoading {
	
	//JVM--Main-->public static void main(String[] args)

	public static void main(String[] args) {
		System.out.println("This is main method");
		
		main(25);

	}
	
	public static void main(int a) {
		System.out.println("This is main method with int");
		int x[]= {};
		
		main(x);
	}
	
	public static void main(int[] a) {
		System.out.println("This is main method with int with array");
	}

}
