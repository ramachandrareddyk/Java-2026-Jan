package java_Sessions;

public class Employee {
	
	//class is the blue print or template
	//data members
	//methods
	//Constructors
	//blocks
	
	//object: it is a real world entity

	
	//Global variables/instance variable
	String name;
	int age;
	double salary;
	boolean isPerm;
	char Gender;
	
	
	public static void main(String[] args) {
		
		//create the object using new keyword
		
		
		Employee emp = new Employee();//rhs
		
		//Employee: Class name
		//emp: object reference
		//=: assignment operater
		//new : is the key word to create an object
		//Employee(): This an object/inatence of the class
		
		System.out.println(emp.name);//null
		System.out.println(emp.age);//0
		System.out.println(emp.salary);//0.0
		System.out.println(emp.isPerm);//false
		System.out.println(emp.Gender);//
		
		System.out.println("----------");
		emp.name="Pooja";
		emp.age=26;
		emp.salary=90000.89;
		emp.isPerm=true;
		emp.Gender='F';
		
		System.out.println(emp.name);
		System.out.println(emp.age);
		System.out.println(emp.salary);
		System.out.println(emp.isPerm);
		System.out.println(emp.Gender);
		
		Employee emp1= new Employee();
		
		System.out.println(emp1.name);//null
		System.out.println(emp1.age);//0
		System.out.println(emp1.salary);//0.0
		System.out.println(emp1.isPerm);//false
		System.out.println(emp1.Gender);//
		
		emp1.name="Ravi";
		emp1.age=34;
		
		System.out.println(emp1.name+" "+emp1.age+" "+emp1.salary+" "+emp1.isPerm+" "+emp1.Gender);
		
		emp1.salary=67000.00;
		System.out.println(emp1.name+" "+emp1.age+" "+emp1.salary+" "+emp1.isPerm+" "+emp1.Gender);
		
		
		//no reference objects
		new Employee().name="Tom";
		new Employee().age=45;
		
		System.out.println(new Employee().name);
		
		//null pointer object ref
		Employee e2=new Employee();
//		e2=null;
//		
//		e2.name="Naveen";
//		e2.age=34;
//		
//		System.out.println(e2.name);
//		System.out.println(e2.age);
		
		System.gc();
		
		Employee e3;//local var
		e3= new Employee();
		e3.name="Test";
		System.out.println(e3.name);
		
	

	}

}
