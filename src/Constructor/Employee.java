package Constructor;

public class Employee {

	String name;
	int age;
	double salary;
	char gender;
	String DOB;
	boolean isPerm;

	static String CompanyName = "IBM";

	// Constructor
	// Constructor name must be class a name
	// it looks likes a method/function but its not a method
	// Constructor will not return values, can not be void as well

	// Types of cost
	// 1. Default/non Parameterized COnstructor
	// 2. Parameterized const

//	public Employee() {
//		System.out.println("This Constructor");
//	}
//	
//	public Employee(int a) {
//		System.out.println("This Constructor with one input");
//	}
	public Employee(int age, String name) {
		System.out.println("This Constructor with name and age");
	}
	

	public Employee(String name, int age, double salary, char gender, String DOB, boolean isPerm) {
		
		this(20,"Mahesh");

		this.name = name;
		this.age = age;
		this.gender = gender;
		this.DOB = DOB;
		this.isPerm = isPerm;
		this.salary = salary;
		
		

	}

	public Employee(String name, int age, double salary, char gender, String DOB) {

		this.name = name;
		this.age = age;
		this.gender = gender;
		this.DOB = DOB;
		this.salary = salary;

	}

	public Employee(String name, int age, char gender, String DOB) {

		this.name = name;
		this.age = age;
		this.gender = gender;
		this.DOB = DOB;

	}

	public void m1() {
		System.out.println("This is m1");
		
		Employee emp= new Employee(20,"Ravi");
	}

	public static void main(String[] args) {

//		Employee emp= new Employee();
//		
//		Employee emp1= new Employee(20);
//		
//		Employee emp2= new Employee(20, "Mahesh");

		Employee emp3 = new Employee("Mahesh", 35, 45000.0, 'M', "24/07/1990", true);

		System.out.println(emp3.name + " " + emp3.age + " " + emp3.salary + " " + emp3.gender + " " + emp3.DOB + " "
				+ emp3.isPerm);

	}

}
