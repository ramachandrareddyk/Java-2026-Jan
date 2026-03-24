package exceptionHandling;

import java.io.FileInputStream;

public class Employee {

	String name;

	// Exception: abnormal termination of the program

	// try catch
	// throws
	// throw
	// finally

	// types of exceptions
	// there re 2 types of exceptions
	// 1. Checked exceptions/compile time exceptions
	// 2. Un chedked Exceptions/runtime exception

	// we can't write multiple try blocks
	// but we can write multiple catch blocks
	
	//we can write the nested try catch blocks
	
	//Exception is the parent class for all the exceptions
	//Throwable is the parent class for Exception
	
	

	public static void main(String[] args) {
		System.out.println("A");
		System.out.println("B");
		System.out.println("C");
		System.out.println("D");

		try {
			System.out.println(9 / 3);// unCHecked exception
			try {

			Employee emp = new Employee();
			emp = null;

			emp.name = "Ram";// NPE
			System.out.println(emp.name);
			}catch (Exception e) {
				e.printStackTrace();
			}

		} catch (ArithmeticException e) {
			e.printStackTrace();
		} catch (NullPointerException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} catch (Throwable e) {
			e.printStackTrace();
		}

		System.out.println("E");
		System.out.println("F");
		System.out.println("G");

		// testing;

		// FileInputStream ip= new FileInputStream("test.xlasx"); //Checked exception

	}

}
