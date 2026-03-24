package java_Sessions;

public class StaticKeyWord {
	
	//static keyword we can use for 
	//variable
	//Methods
	//Blocks
	
	String name;
	int age;
	double salary;
	boolean isPerm;
	char gender;
	
	static String companyName="IBM";
	
	//CMA: Comman Memory Allocation

	public static void main(String[] args) {
		
		StaticKeyWord ss= new StaticKeyWord();
		
		ss.name="Peter";
		ss.age=36;
		ss.gender='M';
		
		System.out.println(ss.name+" "+ss.age+" "+ss.gender+" "+ss.salary+" "+ss.isPerm+" "+companyName);
		
		
		//StaticKeyWord.t1();
		
		
		
		m1();
		StaticKeyWord.m1();
		m1(0);
		ss.m1();

	}
	
	public void t1() {
		System.out.println("This is t1");
	}
	
	public static void m1() {
		System.out.println("This is m1 method");
	}
	
	public static void m1(int a) {
		System.out.println("This is m1 method with one parameter");
	}


}
