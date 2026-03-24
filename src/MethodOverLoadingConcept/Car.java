package MethodOverLoadingConcept;

public class Car {
	
	
	//Method overriding is allows a child/sub class to provide its own implimentation of the method that is alredy defined in parent class
	//to perform method overriding we need to perform inheritence
	
	//run time poly
	
	//to perform mrthod overriding return type should be same
	
	//We can not able to override the private methods
	//we can't able to override the final methods
	
	
	public Car() {
		System.out.println("This is Car const");
	}
	
	public Car(int x) {
		System.out.println("This is Car const with one parameter");
	}
	
	
	public void start() {
		System.out.println("Car----start");
	}
	
	public void stop() {
		System.out.println("Car----stop");
	}
	
	public void Break() {
		System.out.println("Car----break");
	}
	
	public int carService(String location) {
		
		int serviceCost=6000;
		return serviceCost;
	}
	
	public static void m1() {
		System.out.println("This is m1");
	}
	
	final void m2() {
		System.out.println("This is m2");
	}
	
	private void m3() {
		System.err.println("This is m3");
	}

}
