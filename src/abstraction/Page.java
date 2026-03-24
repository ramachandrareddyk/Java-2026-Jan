package abstraction;

public abstract class Page {
	
	//Abstraction is the process of hiding the implementation
	//and showing only the required functionality
	
	
	//Abstraction we can perform in two ways
	
	//1. Absract class
	//2. Interface--only 100%
	
	//rule-1
	//to create the abstract class we have to use abstract key word
	
	//to implement the abstract methods abstract calss should be extent
	
	//we can achive 0 to 100 % abstacrion
	//100% abstraction :yes
	//0% abstraction: yes
	//partial abstraction: yes
	
	//abstract class have abstract methds and non abstract methods
	
	//abstrct class allowed constuctor
	
	//we can't able to use final keyword for abstract methods
	//for non abstract methods we can use final keyword
	
	//for abstract methods static keyword is not allowed
	
	
	//we can't create the object for abstract class
	
	//abstract methods
	//abstract methods can't accept the method body only declaration
	//to create the abstract methods we have to use abstract key word
	
	public Page() {
		System.out.println("Page const....default");
	}
	
	public Page(int a) {
		System.out.println("Page const....default");
	}
	public Page(int a,int b) {
		System.out.println("Page const....default");
	}
	
	public abstract void title();
	
	public abstract void url();
	
	public abstract void test();
	
	//public static abstract void t1();
	
	public void loading() {
		System.out.println("Page loading in 20 mins");
	}
	
	public void login() {
		System.out.println("This is login");
	}
	
	public final void displayLogo() {
		System.out.println("My logo.png");
	}
	
	public static void m1() {
		System.out.println("This is m1");
	}

}
