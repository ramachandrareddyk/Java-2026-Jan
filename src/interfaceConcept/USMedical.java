package interfaceConcept;

public interface USMedical extends WHO{
	
	//for interface we can not create the object
	
	int min_fee=100;
	
	int surgeryFee=20000;
	
	//interface variables are default static and final nature
	//final methods are not allowed
	
	
	public void physioService();
	
	public void dentalService();
	
	public void oncologyService();
	
	public void emergencyService();
	
//	public final void test() {
//		System.out.println("Testing");
//	}
//	
	
//	private void m2();
	//without method body private methods are not allowed
	
//can i have method with method body in interface?--Yes
	
	//after JDK 1.8
	//method with body but with static 
	
	private static void m1() {
		System.out.println("This m1");
	}
	
	public static void m2() {
		System.out.println("This is m2 from US");
	}
	
	default void medicalInsurence() {
		System.out.println("US ---Medical insurence");
	}

}
