package java_Sessions;

public class MethodChainingConcept {

	public static void main(String[] args) {
		
		MethodChainingConcept mc= new MethodChainingConcept();
		
		mc.m1();
	}
	
	public void m1() {
		System.out.println("This is m1");
		m2();
	}
	public void m2() {
		System.out.println("This is m2");
		m3();
	}
	
	public void m3() {
		System.out.println("This is m3");
		m4();
	}
	
	public void m4() {
		System.out.println("This is m4");
		m5();
	}
	
	public void m5() {
		System.out.println("This is m5");
		m7();
		
		MethodChainingConcept.m7();
	}
	
	public static void m6() {
		System.out.println("This is m6");
		m7();
	}
	
	
	public static void m7() {
		System.out.println("This is m7");
		
		MethodChainingConcept obj= new MethodChainingConcept();
		
		obj.m5();
	}
	
	
	
	
	
	//Non static -- Non Static : Direct calling(no object is not required)
	//static -- Static : Direct calling/class name
	//Non static --- to static:Direct calling/class name
	//static ---non static : create the object and call

}
