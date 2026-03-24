package inheritence;

public class C extends B{
	
	
	public static void main(String[] args) {
		
		C c= new C();
		
		c.name="Peter";
		c.m1();
		
		c.t1();
		
		c.z1();
		
	}
	
	
	public void z1() {
		System.out.println("C----z1");
	}

}
