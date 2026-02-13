package java_Sessions;

public class IfElseConcept {

	public static void main(String[] args) {
	//Comparison operates: <,>,<=,>=,==
		
		System.out.println(10==20);//false
		
		int x=10;
		int y=20;
		System.out.println(x<y);//true
		
		if(x>y) {
			System.out.println("x is gr then y");
		}else {
			System.out.println("y is gr then x");
		}
		
		if(false) {
			System.out.println("Hello...");
		}else {
			System.out.println("Bye....");
		}
		
		boolean flag=true;
		
		if(flag) {
			System.out.println("Hello Java...");
		}else {
			System.out.println("Bye Java....");
		}
		
		
		boolean isHeadless=true;
		
		if(isHeadless) {
			System.out.println("Run test cases in head less mode");
		}else {
			System.out.println("Run Test Cases in normal mode");
		}
		
		if(10<15) {
			System.out.println("Testing");
		}
		System.out.println("------------");
		//nested if/else
		int marks=90;
		if(marks<=100) {
			if(marks>=90) {
				System.out.println("Grade A");
				if(marks>=95) {
					System.out.println("Grade A++");
					if(marks==100) {
						System.out.println("0 tution fee");
					}else {
						System.out.println("10% tution fee");
					}
				}
			}
			
		}else {
			System.out.println("Invalid Marks");
		}
		
		
		String browserName="edge";
		
//		if(browserName.equals("chrome")) {
//			System.out.println("Launch chrome browser");
//		}
//		
//		if(browserName.equals("firefox")) {
//			System.out.println("Launch firefox browser");
//		}
//		
//		if(browserName.equals("safari")) {
//			System.out.println("Launch safari browser");
//		}
//		
//		if(browserName.equals("ie")) {
//			System.out.println("Launch ie browser");
//		}else {
//			System.out.println("Please pass the correct browsername : "+browserName);
//		}
		
		//if else if
		
		if(browserName.equals("chrome")) {
			System.out.println("Launch chrome browser");
		}
		
		else if(browserName.equals("firefox")) {
			System.out.println("Launch firefox browser");
		}
		
		else if(browserName.equals("safari")) {
			System.out.println("Launch safari browser");
		}
		
		else if(browserName.equals("ie")) {
			System.out.println("Launch ie browser");
		}else {
			System.out.println("Please pass the correct browsername : "+browserName);
		}
		
		int k=10;
		int l=20;
		int m=30;
		
		
		if(k<l && k<m) {
			System.out.println("k is the largest value");
		}else {
			System.out.println("K is not largest value");
		}
		

		if(k<l || k>m) {
			System.out.println("k is the largest value");
		}else {
			System.out.println("K is not largest value");
		}
		
	
		int c=0, d=15, e=34,f=-16,g=75;
		//Largest num=75
		//smalest=-16
		
		

	}

}
