package Encapsulation;

public class Employee {
	
	private String name;
	private int age;
	private double salary;
	private String City;
	
	public Employee(String name, int age, double salary, String city) {
		this.name=name;
		this.age=age;
		this.salary=salary;
		this.City= city;
	}
	
	
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	public String getCity() {
		return City;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void setCity(String city) {
		City = city;
	}

}
