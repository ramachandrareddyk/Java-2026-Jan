package java_Sessions;

public class MathematicalOperation {

	public static void main(String[] args) {
	
		System.out.println(1+2);//3
		
		System.out.println(10/2);
		
		int x=10;
		int y=20;
		System.out.println(x+y);//30
		System.out.println(y/x);//2
		
		System.out.println(9/2);//4
		//   int/int=int
		//if any one number is decimal the result will be a decimal
		
		System.out.println(9/2.0);//4.5
		System.out.println(9.0/2);//4.5
		System.out.println(9.0/2.0);//4.5
		
		System.out.println(10.0/2);
		
		//System.out.println(9/0);//java.lang.ArithmeticException: / by zero
		System.out.println(9.0/0);//Infinity
		System.out.println(0/9);//0
		
		System.out.println(9/0.0);//Infinity
		System.out.println(9.0/0.0);//Infinity
		
		//System.out.println(0/0);// java.lang.ArithmeticException: / by zero
		
		//System.out.println(-1/0);// java.lang.ArithmeticException: / by zero
		
		System.out.println(2/9);//0
		//actually 0.22222222222 but it will print only 0 becouse of both values are int
		
		System.out.println(0.0/0.0);//NaN--Not A Number
		System.out.println(0.0/0);//NaN--Not A Number
		System.out.println(0/0.0);//NaN--Not A Number
		
		//if use / we will get divisable value
		//10/2=5
		//if we use % we will get reminder value
		
		//10/2=0
		
		System.out.println(10%2);//0
		System.out.println(9%2);//1
		System.out.println(100%3);//1
		
		//System.out.println(9%0);// java.lang.ArithmeticException: / by zero
		
		System.out.println(10*5);//50
		
		System.out.println(10-5);//5
		

	}

}
