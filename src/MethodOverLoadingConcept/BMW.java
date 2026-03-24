package MethodOverLoadingConcept;

public class BMW extends Car {
	
	
	public BMW() {
		super(10);
		System.out.println("This is BMW const");
	}

	public void start() {
		System.out.println("BMW Car----start");
	}

	
	public int carService(String location) {

		int serviceCost = 6000;
		return serviceCost;
	}
	
	
	private void m3() {
		System.err.println("This is m3");
	}
	
//	final void m2() {
//		System.out.println("This is m2");
//	}
	public static void m1() {
		System.out.println("This is m1");
	}

}
