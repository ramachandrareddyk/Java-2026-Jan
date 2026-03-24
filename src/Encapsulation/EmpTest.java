package Encapsulation;

public class EmpTest {

	public static void main(String[] args) {
		
		
	
	
//	emp.setName("Peter");
//	String name=emp.getName();
//	System.out.println(name);
//	
//	emp.setAge(35);
//	System.out.println(emp.getAge());
//	
//	emp.setCity("HYD");
//	System.out.println(emp.getCity());
//	
//	emp.setSalary(45000.0);
//	System.out.println(emp.getSalary());
	
	//Post-create
	Employee emp= new Employee("Pooja",34,45000,"BLR");
	
	//retrive Data--Get
	System.out.println(emp.getName()+" "+emp.getAge()+" "+emp.getSalary()+" "+emp.getCity());
	
	//update---Put
	emp.setName("Veena");
	emp.setCity("HYD");
	
	//retrive Data--Get
		System.out.println(emp.getName()+" "+emp.getAge()+" "+emp.getSalary()+" "+emp.getCity());

	}

}
