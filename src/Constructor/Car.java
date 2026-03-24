package Constructor;

public class Car {

	String name;
	String color;
	double price;
	String modal;
	String chasisNum;

	public Car(String name, String color) {
		this.name = name;
		this.color = color;
	}

	public Car(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public Car(String name, double price, String color) {
		this.name = name;
		this.price = price;
		this.color = color;
	}

	public Car(String name, double price, String color, String modal, String chasisNum) {
		this.name = name;
		this.price = price;
		this.color = color;
		this.modal = modal;
		this.chasisNum = chasisNum;
	}

	public static void main(String[] args) {

		Car c1 = new Car("BMW","Black");
		Car c2 = new Car("Audi",5600000.0);
		Car c3 = new Car("Honda",3000000.0,"Red");
		Car c4 = new Car("Maruthi",1000000.0,"Blue","Baleno","ERT45667hed456");
		
		System.out.println(c1.name+" "+c1.color+" "+c1.modal+" "+c1.price+" "+c1.chasisNum);
		System.out.println(c2.name+" "+c2.color+" "+c2.modal+" "+c2.price+" "+c2.chasisNum);
		System.out.println(c3.name+" "+c3.color+" "+c3.modal+" "+c3.price+" "+c3.chasisNum);
		System.out.println(c4.name+" "+c4.color+" "+c4.modal+" "+c4.price+" "+c4.chasisNum);
	}

}
