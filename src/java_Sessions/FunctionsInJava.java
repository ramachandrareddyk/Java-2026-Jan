package java_Sessions;

import java.io.ObjectInputStream.GetField;
import java.util.ArrayList;

public class FunctionsInJava {
	
	//Function/method
	
	//method is block of code or
	//collection of statements or
	//set of code to perform perticuler task

	public static void main(String[] args) {
		FunctionsInJava obj= new FunctionsInJava();
		obj.test();
		
		obj.calc();
		
		int i=obj.getNumber();
		System.out.println(i);
		
		int z=obj.add();
		System.out.println(z);
		System.out.println(obj.add());
		
		obj.add1(30, 40);
		
		obj.add1(100, 200);
		
		int sum=obj.addition(67, 78);
		System.out.println(sum);
		System.out.println(obj.addition(40, 50));
		
		System.out.println(obj.getData(45, 34, 23));
		
		obj.getUserData("tom");
		
		if(obj.getFlag(false)==true) {
			System.out.println("Emp is Perm");
		}else {
			System.out.println("Emp is not perm");
		}

	}
	
	//1. no input no return
	public void test() {
		System.out.println("Testing");
	}
	
	public void calc() {
		System.out.println("Cac method");
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);//30
	}
	
	//2. no input but some return
	public int getNumber() {
		System.out.println("Get Number");
		int fee=50000;
		int tax=250;
		int total=fee+tax;
		
		return total;
	}
	
	public int add() {
		System.out.println("Add method");
		int x=56;
		int y=44;
		//int z=x+y;
		return x+y;
	}
	
	//3. some input but no return
	
	public void add1(int a, int b) {
		System.out.println("Adding two values");
		int sum=a+b;
		System.out.println(sum);
	}
	
	//4. some input and some return
	
	public int addition(int a, int b) {
		System.out.println("Adding two numbers");
		int sum=a+b;
		return sum;
	}
	
	public String getName() {
		return "Tom";
	}
	
	public char getChar(char ch) {
		return ch;
	}
	
	public int getData(int a, int b,int c) {
		System.out.println("Get Data method");
		return a+b+c;
	}
	
	public String[] getSubjects() {
		String subjects[]= {"Java", "Python","C#", "JS"};
		return subjects;
	}
	
	public ArrayList<Integer> getPriceList() {
		ArrayList<Integer> priceList= new ArrayList<Integer>();
		priceList.add(45);
		priceList.add(67);
		
		return priceList;
	}
	
	public void getUserData(String name) {
		if(name.equals("tom")) {
			System.out.println(name+" Is Team Lead");
		}else if(name.equals("Peter")) {
			System.out.println(name+" Is Manager");
		}else {
			System.out.println("Not a team member");
		}
	}
	
	public boolean getFlag(boolean isPerm) {
		return isPerm;
				
	}

}
