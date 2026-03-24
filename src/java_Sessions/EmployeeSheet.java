package java_Sessions;

public class EmployeeSheet {

	// Method overloading: Part poly(many)+morphisam/ compile time poly

	// Class having multiple methods
	// with same method name
	// with differnt parameters
	// and with different number of parameters and dif sequence of parameters

	public static void main(String[] args) {

		EmployeeSheet e = new EmployeeSheet();

		e.test();
		e.test(17, "test");

	}

	public void test() {// 0 param
		System.out.println("This is test");
	}

	public void test(int a) {// 1 param
		System.out.println("This is test with in param");
	}

	public void test(String a) {
		System.out.println("This is test string param");
	}

	public void test(String a, String b) {
		System.out.println("This is test with 2 string param");
	}

	public void test(String a, int b) {
		System.out.println("This is test with string and int param");
	}

	public void test(int a, String b) {
		System.out.println("This is test with int and String param");
	}

	public int m1() {
		System.out.println("This is m1");
		return 10;
	}

	public String m1(int x) {
		System.out.println("This is m1");
		return "Test";
	}

	// login

	public void login() {

	}

	public void login(String username, String pass) {

	}

	public void login(String username, String pass, int OTP) {

	}

	public void login(String username, int otp) {

	}

	public void login(String username, int otp, String auth) {

	}

	// product search in flipkart, amazon

	public void search(String productname) {

	}

	public void search(String productname, String color) {

	}

	public void search(String productname, String color, int ram) {

	}

	public void search(String productname, String color, int ram, String price) {

	}

	// payment
	public void doPayment(String UPI) {

	}

	public void doPayment(String creditNum, String CVV, String ExpDate) {

	}

	public void doPayment(String username, String pass, int otp) {

	}
	
	public double caluculateTax(int totalIncome, int bonus) {
		System.out.println("Caluculate tax");
		
		double tax=(totalIncome*30)/100 +(bonus*5)/100;
		
		return tax;
	}
	
	public double caluculateTax(int totalIncome, int bonus, int stocksProfit) {
		System.out.println("Caluculate tax");
		
		double tax=(totalIncome*30)/100 +(bonus*5)/100 +(stocksProfit*20)/100;
		
		return tax;
	}

}
