package java_Sessions;

public class Car {
	
	String name;
	double price;
	String ModalNum;
	
	static int wheels=4;
	static int keys=2;
	
	
	public static void main(String[] args) {
		Car c1= new Car();
		c1.name="BMW";
		c1.price=40;
		c1.ModalNum="x5";
		
		Car c2= new Car();
		c2.name="Audi";
		c2.price=30;
		c2.ModalNum="Q4";
		
		Car c3= new Car();
		c3.name="Honda";
		c3.price=20;
		c3.ModalNum="City";
		
		//direct access
		System.out.println(wheels);
		
		//access using class name
		System.out.println(Car.wheels);
		
		//object ref
		System.out.println(c1.wheels);
		System.out.println(c1.keys);
		
		System.out.println(c1.name+" "+c1.price+" "+c1.ModalNum+" "+ Car.wheels+" "+Car.keys);
		System.out.println(c2.name+" "+c2.price+" "+c2.ModalNum+" "+ Car.wheels+" "+Car.keys);
		System.out.println(c3.name+" "+c3.price+" "+c3.ModalNum+" "+ Car.wheels+" "+Car.keys);
		
		
	}
	

}
