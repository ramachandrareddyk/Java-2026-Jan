package java_Sessions;

public class TestingStack {
	
	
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
		//m1();
	}

	public static void main(String[] args) {
		TestingStack st= new TestingStack();
		System.out.println("Thsi is my first java prog");
		st.m1();

	}

}
